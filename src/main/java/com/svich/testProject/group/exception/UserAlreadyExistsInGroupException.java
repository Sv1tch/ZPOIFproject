package com.svich.testProject.group.exception;

import com.svich.testProject.common.exception.DuplicateResourceException;

public class UserAlreadyExistsInGroupException extends DuplicateResourceException {
    public UserAlreadyExistsInGroupException(String message) {
        super(message);
    }
}
