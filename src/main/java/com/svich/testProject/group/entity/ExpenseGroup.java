package com.svich.testProject.group.entity;

import com.svich.testProject.common.entity.BaseEntity;
import com.svich.testProject.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "expense_group")
public class ExpenseGroup extends BaseEntity {

    @Column(
            nullable = false,
            length = 100
    )
    private String name;

    @Column(
            length = 500
    )
    private String description;

    @Column(
            name = "base_currency",
            nullable = false,
            length = 3
    )
    @Builder.Default
    private String baseCurrency = "PLN";

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "created_by_id",
            nullable = false
    )
    @ToString.Exclude
    private User createdBy;

    @Column(
            nullable = false
    )
    @Builder.Default
    private boolean active = true;
}
