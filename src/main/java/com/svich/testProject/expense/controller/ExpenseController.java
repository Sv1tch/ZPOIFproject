package com.svich.testProject.expense.controller;

import com.svich.testProject.expense.dto.request.CreateExpenseRequest;
import com.svich.testProject.expense.dto.response.ExpenseResponse;
import com.svich.testProject.expense.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups/{groupId}/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(
            @PathVariable Long groupId,
            @Valid @RequestBody CreateExpenseRequest createExpenseRequest
            ){
        ExpenseResponse response = expenseService.createExpense(groupId, createExpenseRequest);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponse>> getGroupExpenses(
            @PathVariable Long groupId
    ){
        List<ExpenseResponse> responses = expenseService.getGroupExpenses(groupId);
        return new ResponseEntity<>(responses, HttpStatus.OK);
    }
}
