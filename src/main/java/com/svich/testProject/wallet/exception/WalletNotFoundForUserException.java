package com.svich.testProject.wallet.exception;

import com.svich.testProject.common.exception.ResourceNotFoundException;

public class WalletNotFoundForUserException extends ResourceNotFoundException {
    public WalletNotFoundForUserException(String message) {
        super(message);
    }
}
