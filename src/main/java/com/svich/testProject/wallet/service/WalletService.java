package com.svich.testProject.wallet.service;

import com.svich.testProject.user.entity.User;
import com.svich.testProject.wallet.dto.request.TopUpRequest;
import com.svich.testProject.wallet.dto.response.WalletResponse;

public interface WalletService {

    void createWalletForUser(User user);
    WalletResponse findByUserId(Long userId);
    WalletResponse topUp(Long userId, TopUpRequest topUpRequest);

}
