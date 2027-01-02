package com.svich.testProject.group.exception;

import com.svich.testProject.common.exception.ForbiddenException;

public class WrongGroupOwnerException extends ForbiddenException {
    public WrongGroupOwnerException(String message) {
        super(message);
    }
}