package com.svich.testProject.expense.dto.response;

import com.svich.testProject.expense.entity.SplitType;
import com.svich.testProject.user.dto.response.UserSummaryResponse;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class ExpenseResponse {

    private Long id;
    private String title;
    private BigDecimal amount;
    private String currency;
    private BigDecimal exchangeRate;
    private BigDecimal convertedAmount;
    private SplitType splitType;
    private UserSummaryResponse paidBy;
    private List<ExpenseSplitResponse> splits;
    private LocalDateTime createdAt;
}
