package com.svich.testProject.expense.exception;

import com.svich.testProject.common.exception.BusinessValidationException;

public class ExchangeRateNotFoundException extends BusinessValidationException {
    public ExchangeRateNotFoundException(String message) {
        super(message);
    }
}
