package com.svich.testProject.expense.dto.request;

import com.svich.testProject.expense.entity.SplitType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class CreateExpenseRequest {

    @NotNull(message = "User id cannot be null")
    private Long paidByUserId;

    @NotBlank(message = "Expense title cannot be blank")
    @Size(max = 150)
    private String title;

    @NotNull(message = "Amount cannot be null")
    @DecimalMin("0.01")
    private BigDecimal amount;

    private String currency;

    private BigDecimal exchangeRate;

    @NotNull(message = "Split type cannot be null")
    private SplitType splitType;

    @NotEmpty(message = "Splits list cannot be empty")
    @Valid
    private List<SplitItemRequest> splits;
}
