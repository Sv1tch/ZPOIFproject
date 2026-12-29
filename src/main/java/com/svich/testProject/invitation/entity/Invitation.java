package com.svich.testProject.invitation.entity;

import com.svich.testProject.common.entity.BaseEntity;
import com.svich.testProject.group.entity.ExpenseGroup;
import com.svich.testProject.invitation.InvitationStatus;
import com.svich.testProject.user.entity.User;
import jakarta.persistence.*;
import jakarta.validation.Constraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "app_invitation")
public class Invitation extends BaseEntity {

    @JoinColumn(name = "invited_by_id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private User groupOwner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id",  nullable = false)
    private ExpenseGroup group;

    @Column(nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvitationStatus status;

    @Column(nullable = false, name = "expires_at")
    private LocalDateTime expiresAt;

    // Token is needed for user to open a link with an invitation
    @Column(nullable = false, unique = true)
    private String token;
}
