package com.svich.testProject.invitation.exceptions;

import com.svich.testProject.common.exception.ResourceNotFoundException;

public class InvitationNotFoundException extends ResourceNotFoundException {
    public InvitationNotFoundException(String message) {
        super(message);
    }
}
