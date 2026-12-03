package com.svich.testProject.wallet.controller;

import com.svich.testProject.wallet.dto.request.TopUpRequest;
import com.svich.testProject.wallet.dto.response.WalletResponse;
import com.svich.testProject.wallet.service.WalletService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<WalletResponse> findByUserId(@PathVariable Long userId){
        WalletResponse response = walletService.findByUserId(userId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/user/{userId}/top-up")
    public ResponseEntity<WalletResponse> topUp(@PathVariable Long userId, @Valid @RequestBody TopUpRequest request){
        WalletResponse response = walletService.topUp(userId, request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
