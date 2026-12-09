package com.svich.testProject.expense.algorithm;

import com.svich.testProject.expense.dto.request.SplitItemRequest;
import com.svich.testProject.expense.entity.ExpenseSplit;
import com.svich.testProject.expense.entity.SplitType;
import com.svich.testProject.user.entity.User;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

@Component
public class ExactSplitStrategy implements SplitStrategy{
    @Override
    public SplitType getSupportedType(){
        return SplitType.EXACT;
    }

    @Override
    public List<ExpenseSplit> calculateSplits(
            BigDecimal totalAmount,
            List<SplitItemRequest> items,
            Map<Long, User> participantMap)
    {
        if(items == null || items.isEmpty()){
            throw new IllegalStateException("Split items list cannot be empty");
        }

        BigDecimal normalizedTotal = totalAmount.setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalValue = BigDecimal.ZERO;

        Set<Long> seenUserIds = new HashSet<>();
        List<ExpenseSplit> splits = new ArrayList<>(items.size());

        for(SplitItemRequest item : items){
            if(!seenUserIds.add(item.getUserId())){
                throw new IllegalStateException("Duplicate user id in split items " + item.getUserId());
            }

            if(item.getValue() == null || item.getValue().compareTo(BigDecimal.ZERO) <= 0){
                throw new IllegalStateException("Exact amount must be greater than zero");
            }

            User userToPay = participantMap.get(item.getUserId());
            if(userToPay == null){
                throw new IllegalStateException("User with id " + item.getUserId() + " is not a valid group participant");
            }

            BigDecimal normalizedShare = item.getValue().setScale(2, RoundingMode.HALF_UP);
            totalValue = totalValue.add(normalizedShare);

            splits.add(ExpenseSplit.builder()
                    .user(userToPay)
                    .owedAmount(normalizedShare)
                    .build());
        }

        if(normalizedTotal.compareTo(totalValue) != 0){
            throw new IllegalStateException(
                    "sum of exact splits (" + totalValue + ") must equal total converted amount (" + normalizedTotal + ")"
            );
        }

        return splits;
    }
}
