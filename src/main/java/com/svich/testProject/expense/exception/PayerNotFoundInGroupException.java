package com.svich.testProject.expense.exception;

import com.svich.testProject.common.exception.BusinessValidationException;

public class PayerNotFoundInGroupException extends BusinessValidationException {
    public PayerNotFoundInGroupException(String message) {
        super(message);
    }
}
