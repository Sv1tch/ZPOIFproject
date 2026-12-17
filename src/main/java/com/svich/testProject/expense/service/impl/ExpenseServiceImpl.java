package com.svich.testProject.expense.service.impl;

import com.svich.testProject.expense.algorithm.SplitStrategy;
import com.svich.testProject.expense.dto.request.CreateExpenseRequest;
import com.svich.testProject.expense.dto.response.ExpenseResponse;
import com.svich.testProject.expense.entity.Expense;
import com.svich.testProject.expense.entity.ExpenseSplit;
import com.svich.testProject.expense.entity.SplitType;
import com.svich.testProject.expense.exception.ExchangeRateNotFoundException;
import com.svich.testProject.expense.exception.InactiveGroupException;
import com.svich.testProject.expense.exception.PayerNotFoundInGroupException;
import com.svich.testProject.expense.exception.SplitTypeStrategyNotFoundException;
import com.svich.testProject.expense.mapper.ExpenseMapper;
import com.svich.testProject.expense.repository.ExpenseRepository;
import com.svich.testProject.expense.service.ExpenseService;
import com.svich.testProject.group.entity.ExpenseGroup;
import com.svich.testProject.group.entity.GroupMember;
import com.svich.testProject.group.exception.GroupNotFoundException;
import com.svich.testProject.group.repository.ExpenseGroupRepository;
import com.svich.testProject.group.repository.GroupMemberRepository;
import com.svich.testProject.user.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service

public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ExpenseGroupRepository expenseGroupRepository;
    private final ExpenseMapper expenseMapper;

    private final GroupMemberRepository groupMemberRepository;

    private final Map<SplitType, SplitStrategy> splitStrategies;

    public ExpenseServiceImpl(
            ExpenseRepository expenseRepository,
            ExpenseGroupRepository expenseGroupRepository,
            ExpenseMapper expenseMapper,
            GroupMemberRepository groupMemberRepository,
            List<SplitStrategy> strategies
    ){
        this.expenseRepository = expenseRepository;
        this.expenseGroupRepository = expenseGroupRepository;
        this.expenseMapper = expenseMapper;
        this.groupMemberRepository = groupMemberRepository;
        this.splitStrategies = strategies.stream().collect(Collectors.toMap(SplitStrategy::getSupportedType, Function.identity()));
    }

    @Override
    @Transactional
    public ExpenseResponse createExpense(Long groupId, CreateExpenseRequest createExpenseRequest){
        ExpenseGroup group = findGroupById(groupId);
        if(!group.isActive()){
            throw new InactiveGroupException("Cannot add expense to an inactive group");
        }

        Map<Long, User> participantsMap = groupMemberRepository.findAllByGroupId(groupId).stream()
                .map(GroupMember::getUser)
                .collect(Collectors.toMap(User::getId, Function.identity()));

        User paidBy = participantsMap.get(createExpenseRequest.getPaidByUserId());

        if(paidBy == null){
            throw new PayerNotFoundInGroupException("Payer with id " + createExpenseRequest.getPaidByUserId() + " is not a member of this group");
        }

        String expenseCurrency = resolveCurrency(createExpenseRequest.getCurrency(), group.getBaseCurrency());
        BigDecimal rate = resolveExchangeRate(expenseCurrency, group.getBaseCurrency(), createExpenseRequest.getExchangeRate());
        BigDecimal convertedAmount = createExpenseRequest.getAmount().multiply(rate).setScale(2, RoundingMode.HALF_UP);

        SplitStrategy strategy = splitStrategies.get(createExpenseRequest.getSplitType());
        if(strategy == null){
            throw new SplitTypeStrategyNotFoundException("Unsupported split type: " + createExpenseRequest.getSplitType());
        }

        List<ExpenseSplit> calculatedSplits = strategy.calculateSplits(
                convertedAmount,
                createExpenseRequest.getSplits(),
                participantsMap
        );

        Expense expense = Expense.builder()
                .group(group)
                .paidBy(paidBy)
                .title(createExpenseRequest.getTitle())
                .amount(createExpenseRequest.getAmount().setScale(2, RoundingMode.HALF_UP))
                .currency(expenseCurrency)
                .exchangeRate(rate)
                .convertedAmount(convertedAmount)
                .splitType(createExpenseRequest.getSplitType())
                .build();

        calculatedSplits.forEach(expense::addSplit);

        Expense savedExpense = expenseRepository.save(expense);

        return expenseMapper.toResponse(savedExpense);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExpenseResponse> getGroupExpenses(Long groupId){
        findGroupById(groupId);
        return expenseRepository.findAllByGroupIdOrderByCreatedAtDesc(groupId).stream().map(expenseMapper::toResponse).toList();
    }

    private ExpenseGroup findGroupById(Long groupId){
        return expenseGroupRepository.findById(groupId).orElseThrow(() -> new GroupNotFoundException("Group with id " + groupId + " not found"));
    }

    private String resolveCurrency(String currency, String baseCurrency){
        if(currency == null || currency.isBlank()){
            return baseCurrency;
        }

        return currency.trim().toUpperCase();
    }

    private BigDecimal resolveExchangeRate(String expenseCurrency, String groupBaseCurrency, BigDecimal requestedRate){
        if(expenseCurrency.equals(groupBaseCurrency)){
            return BigDecimal.ONE;
        }
        if(requestedRate == null || requestedRate.compareTo(BigDecimal.ZERO) <= 0){
            throw new ExchangeRateNotFoundException("Valid exchange rate is required when expense currency (" + expenseCurrency + ") differs from group base currency (" + groupBaseCurrency + ")");
        }

        return requestedRate;
    }
}
