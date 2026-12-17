package com.svich.testProject.expense.dto.response;

import com.svich.testProject.user.dto.response.UserSummaryResponse;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ExpenseSplitResponse {

    private UserSummaryResponse user;
    private BigDecimal owedAmount;
}
