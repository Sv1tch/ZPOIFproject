package com.svich.testProject.expense.exception;

import com.svich.testProject.common.exception.BusinessValidationException;

public class InactiveGroupException extends BusinessValidationException {
    public InactiveGroupException(String message) {
        super(message);
    }
}
