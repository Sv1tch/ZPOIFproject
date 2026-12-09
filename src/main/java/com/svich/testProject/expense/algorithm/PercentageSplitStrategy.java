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
public class PercentageSplitStrategy implements SplitStrategy{

    @Override
    public SplitType getSupportedType(){
        return SplitType.PERCENTAGE;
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
        BigDecimal totalPercentage = BigDecimal.ZERO;
        BigDecimal allocatedAmount = BigDecimal.ZERO;
        Set<Long> seenUserIds = new HashSet<>();
        List<ExpenseSplit> splits = new ArrayList<>(items.size());

        for(SplitItemRequest item : items){
            if(!seenUserIds.add(item.getUserId())){
                throw new IllegalStateException("Duplicate user id in split items " + item.getUserId());
            }

            if(item.getValue() == null || item.getValue().compareTo(BigDecimal.ZERO) <= 0){
                throw new IllegalStateException("Percentage value must be greater than zero");
            }

            User userToPay = participantMap.get(item.getUserId());
            if(userToPay == null){
                throw new IllegalStateException("User with id " + item.getUserId() + " is not a valid group participant");
            }

            totalPercentage = totalPercentage.add(item.getValue());

            BigDecimal share = normalizedTotal.multiply(item.getValue()).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

            allocatedAmount = allocatedAmount.add(share);

            splits.add(ExpenseSplit.builder()
                    .user(userToPay)
                    .owedAmount(share)
                    .build());
        }

        if(totalPercentage.compareTo(new BigDecimal("100")) != 0){
            throw new IllegalStateException("Percentages must sum up to 100%, got: " + totalPercentage);
        }

        BigDecimal remainder = normalizedTotal.subtract(allocatedAmount);

        if(remainder.compareTo(BigDecimal.ZERO) != 0){
            ExpenseSplit firstSplit = splits.getFirst();
            firstSplit.setOwedAmount(firstSplit.getOwedAmount().add(remainder));
        }

        return splits;
    }
}
