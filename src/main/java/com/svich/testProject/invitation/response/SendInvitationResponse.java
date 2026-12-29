package com.svich.testProject.invitation.response;

import com.svich.testProject.invitation.InvitationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class SendInvitationResponse {
    long invitationId;
    String email;
    LocalDateTime createdAt;
    LocalDateTime expiresAt;
    InvitationStatus status;
}
