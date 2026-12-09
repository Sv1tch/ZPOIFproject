package com.svich.testProject.expense.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class SplitItemRequest {

    @NotNull(message = "User id cannot be null")
    private Long userId;

    private BigDecimal value;
}
