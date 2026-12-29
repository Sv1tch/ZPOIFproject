package com.svich.testProject.invitation.exceptions;

import com.svich.testProject.common.exception.DuplicateResourceException;

public class InvalidInvitationException extends DuplicateResourceException {
    public InvalidInvitationException(String message) {
        super(message);
    }
}
