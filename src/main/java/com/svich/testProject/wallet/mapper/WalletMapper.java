package com.svich.testProject.wallet.mapper;

import com.svich.testProject.user.dto.response.UserSummaryResponse;
import com.svich.testProject.wallet.dto.response.WalletResponse;
import com.svich.testProject.wallet.entity.Wallet;
import org.springframework.stereotype.Component;

@Component
public class WalletMapper {

    public WalletResponse toResponse(Wallet wallet, UserSummaryResponse user){
        WalletResponse response = new WalletResponse();

        response.setId(wallet.getId());
        response.setUser(user);
        response.setBalance(wallet.getBalance());
        response.setCurrency(wallet.getCurrency());
        response.setUpdatedAt(wallet.getUpdatedAt());

        return response;
    }
}
