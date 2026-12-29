package com.svich.testProject.invitation.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
public class SendInvitationRequest {
    long groupId;
    long userId;
    @NotBlank(message = "Email can't be blank")
    @Email(message = "Invalid email address")
    String email;
}
