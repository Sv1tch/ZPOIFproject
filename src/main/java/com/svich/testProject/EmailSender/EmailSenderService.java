package com.svich.testProject.EmailSender;

import com.svich.testProject.invitation.entity.Invitation;

public interface EmailSenderService {
    void sendInvitation(String email, String token, String groupName);
}
