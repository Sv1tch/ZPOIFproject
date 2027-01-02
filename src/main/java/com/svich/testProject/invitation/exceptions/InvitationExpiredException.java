package com.svich.testProject.invitation.exceptions;

import com.svich.testProject.common.exception.GoneException;

public class InvitationExpiredException extends GoneException {
    public InvitationExpiredException(String message) {
        super(message);
    }
}
