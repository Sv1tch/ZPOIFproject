package com.svich.testProject.expense.algorithm;

import com.svich.testProject.expense.dto.request.SplitItemRequest;
import com.svich.testProject.expense.entity.ExpenseSplit;
import com.svich.testProject.expense.entity.SplitType;
import com.svich.testProject.user.entity.User;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface SplitStrategy {
    SplitType getSupportedType();
    List<ExpenseSplit> calculateSplits(BigDecimal totalAmount, List<SplitItemRequest> items, Map<Long, User> participantMap);
}
