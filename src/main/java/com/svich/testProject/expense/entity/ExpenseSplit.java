package com.svich.testProject.expense.entity;

import com.svich.testProject.common.entity.BaseEntity;
import com.svich.testProject.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "app_expense_splits")
public class ExpenseSplit extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "expense_id", nullable = false)
    @ToString.Exclude
    private Expense expense;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    private User user;

    @Column(name = "owed_amount", nullable = false, precision = 19, scale = 4)
    private BigDecimal owedAmount;

}
