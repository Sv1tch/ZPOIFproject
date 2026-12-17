package com.svich.testProject.expense.exception;

import com.svich.testProject.common.exception.BusinessValidationException;

public class SplitTypeStrategyNotFoundException extends BusinessValidationException {
    public SplitTypeStrategyNotFoundException(String message) {
        super(message);
    }
}
