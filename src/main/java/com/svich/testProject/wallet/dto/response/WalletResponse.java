package com.svich.testProject.wallet.dto.response;

import com.svich.testProject.user.dto.response.UserSummaryResponse;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class WalletResponse {

    private Long id;
    private UserSummaryResponse user;
    private BigDecimal balance;
    private String currency;
    private LocalDateTime updatedAt;
}
