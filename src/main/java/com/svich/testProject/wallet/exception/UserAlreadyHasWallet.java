package com.svich.testProject.wallet.exception;

import com.svich.testProject.common.exception.DuplicateResourceException;

public class UserAlreadyHasWallet extends DuplicateResourceException {
    public UserAlreadyHasWallet(String message) {
        super(message);
    }
}
