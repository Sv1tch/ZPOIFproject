package com.svich.testProject.expense.entity;

import com.svich.testProject.common.entity.BaseEntity;
import com.svich.testProject.group.entity.ExpenseGroup;
import com.svich.testProject.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "app_expense")
public class Expense extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    @ToString.Exclude
    private ExpenseGroup group;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paid_by_id", nullable = false)
    @ToString.Exclude
    private User paidBy;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(nullable = false, length = 3)
    @Builder.Default
    private String currency = "PLN";

    @Column(name = "exchange_rate", nullable = false, precision = 19, scale = 6)
    @Builder.Default
    private BigDecimal exchangeRate = BigDecimal.ONE;

    @Column(name = "converted_amount", nullable = false, precision = 19, scale = 4)
    private BigDecimal convertedAmount;

    @Column(name = "split_type", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private SplitType splitType;

    @Builder.Default
    @OneToMany(mappedBy = "expense", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<ExpenseSplit> splits = new ArrayList<>();

    public void addSplit(ExpenseSplit split){
        splits.add(split);
        split.setExpense(this);
    }
}
