package com.svich.testProject.wallet.entity;

import com.svich.testProject.common.entity.BaseEntity;
import com.svich.testProject.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "app_wallet")
public class Wallet extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    @ToString.Exclude
    private User user;

    @Builder.Default
    @Column(
            nullable = false,
            precision = 19,
            scale = 4
    )
    private BigDecimal balance = BigDecimal.ZERO;

    @Builder.Default
    @Column(
            nullable = false,
            length = 3
    )
    private String currency = "PLN";
}
