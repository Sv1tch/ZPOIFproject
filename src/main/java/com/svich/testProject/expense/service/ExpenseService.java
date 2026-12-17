package com.svich.testProject.expense.service;

import com.svich.testProject.expense.dto.request.CreateExpenseRequest;
import com.svich.testProject.expense.dto.response.ExpenseResponse;

import java.util.List;

public interface ExpenseService {

    ExpenseResponse createExpense(Long groupId, CreateExpenseRequest request);
    List<ExpenseResponse> getGroupExpenses(Long groupId);
}
