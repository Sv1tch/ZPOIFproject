package com.svich.testProject.group.exception;

import com.svich.testProject.common.exception.ResourceNotFoundException;

public class GroupNotFoundException extends ResourceNotFoundException {
    public GroupNotFoundException(String message) {
        super(message);
    }
}
