package com.svich.testProject.expense.mapper;

import com.svich.testProject.expense.dto.request.CreateExpenseRequest;
import com.svich.testProject.expense.dto.response.ExpenseResponse;
import com.svich.testProject.expense.dto.response.ExpenseSplitResponse;
import com.svich.testProject.expense.entity.Expense;
import com.svich.testProject.expense.entity.ExpenseSplit;
import com.svich.testProject.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ExpenseMapper {

    private final UserMapper userMapper;

    public ExpenseSplitResponse toSplitResponse(ExpenseSplit split){
        ExpenseSplitResponse response = new ExpenseSplitResponse();

        response.setUser(userMapper.toSummaryResponse(split.getUser()));
        response.setOwedAmount(split.getOwedAmount());

        return response;
    }

    public ExpenseResponse toResponse(Expense expense){
        ExpenseResponse response = new ExpenseResponse();

        response.setId(expense.getId());
        response.setTitle(expense.getTitle());
        response.setAmount(expense.getAmount());
        response.setCurrency(expense.getCurrency());
        response.setExchangeRate(expense.getExchangeRate());
        response.setConvertedAmount(expense.getConvertedAmount());
        response.setSplitType(expense.getSplitType());
        response.setPaidBy(userMapper.toSummaryResponse(expense.getPaidBy()));
        response.setSplits(expense.getSplits().stream().map(this::toSplitResponse).toList());
        response.setCreatedAt(expense.getCreatedAt());

        return response;
    }
}
