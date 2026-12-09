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
public class EqualSplitStrategy implements SplitStrategy{

    @Override
    public SplitType getSupportedType(){
        return SplitType.EQUAL;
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
        BigDecimal baseShare = normalizedTotal.divide(BigDecimal.valueOf(items.size()), 2, RoundingMode.HALF_UP);
        BigDecimal remainder = normalizedTotal.subtract(baseShare.multiply(BigDecimal.valueOf(items.size())));
        List<ExpenseSplit> splits = new ArrayList<>(items.size());
        Set<Long> seenUserIds = new HashSet<>();

        for(SplitItemRequest item : items){
            if(!seenUserIds.add(item.getUserId())){
                throw new IllegalStateException("Duplicate user id in split items " + item.getUserId());
            }

            User userToPay = participantMap.get(item.getUserId());

            if(userToPay == null){
                throw new IllegalStateException("User with id " + item.getUserId() + " is not a valid group participant");
            }

            ExpenseSplit split = ExpenseSplit.builder()
                    .user(userToPay)
                    .owedAmount(baseShare)
                    .build();

            splits.add(split);
        }

        if(remainder.compareTo(BigDecimal.ZERO) != 0){
            ExpenseSplit firstSplit = splits.getFirst();
            firstSplit.setOwedAmount(firstSplit.getOwedAmount().add(remainder));
        }

        return splits;
    }
}
