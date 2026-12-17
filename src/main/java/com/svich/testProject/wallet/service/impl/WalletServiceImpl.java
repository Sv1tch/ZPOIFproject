package com.svich.testProject.wallet.service.impl;

import com.svich.testProject.user.entity.User;
import com.svich.testProject.user.mapper.UserMapper;
import com.svich.testProject.wallet.dto.request.TopUpRequest;
import com.svich.testProject.wallet.dto.response.WalletResponse;
import com.svich.testProject.wallet.entity.Wallet;
import com.svich.testProject.wallet.exception.UserAlreadyHasWallet;
import com.svich.testProject.wallet.exception.WalletNotFoundForUserException;
import com.svich.testProject.wallet.mapper.WalletMapper;
import com.svich.testProject.wallet.repository.WalletRepository;
import com.svich.testProject.wallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;
    private final WalletMapper walletMapper;

    private final UserMapper userMapper;

    @Override
    @Transactional
    public void createWalletForUser(User user){
        if(walletRepository.existsByUserId(user.getId())){
            throw new UserAlreadyHasWallet("User with id " + user.getId() + " already has wallet");
        }

        Wallet wallet = new Wallet();
        wallet.setUser(user);

        walletRepository.save(wallet);
    }

    @Override
    @Transactional(readOnly = true)
    public WalletResponse findByUserId(Long userId){
        Wallet wallet = findWalletByUserId(userId);
        User user = wallet.getUser();
        return walletMapper.toResponse(wallet, userMapper.toSummaryResponse(user));
    }

    @Override
    @Transactional
    public WalletResponse topUp(Long userId, TopUpRequest request){
        Wallet wallet = findWalletByUserId(userId);

        wallet.setBalance(wallet.getBalance().add(request.getAmount()));

        return walletMapper.toResponse(wallet, userMapper.toSummaryResponse(wallet.getUser()));
    }

    private Wallet findWalletByUserId(Long userId){
        return walletRepository.findByUserId(userId).orElseThrow(() -> new WalletNotFoundForUserException("Wallet not found for user id " + userId));
    }
}
