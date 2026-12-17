package com.svich.testProject.group.exception;

import com.svich.testProject.common.exception.ResourceNotFoundException;

public class UserNotFoundInGroupException extends ResourceNotFoundException {
    public UserNotFoundInGroupException(String message) {
        super(message);
    }
}
