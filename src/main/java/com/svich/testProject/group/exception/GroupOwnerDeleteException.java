package com.svich.testProject.group.exception;

import com.svich.testProject.common.exception.BusinessValidationException;

public class GroupOwnerDeleteException extends BusinessValidationException {
    public GroupOwnerDeleteException(String message) {
        super(message);
    }
}
