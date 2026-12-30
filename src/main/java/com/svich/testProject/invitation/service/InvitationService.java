package com.svich.testProject.invitation.service;

import com.svich.testProject.group.dto.response.GroupResponse;
import com.svich.testProject.invitation.entity.Invitation;
import com.svich.testProject.invitation.response.InvitationResponse;

public interface InvitationService {

    InvitationResponse addInvitation(long userId, long groupId, String InvitedUserEmail);
    GroupResponse acceptInvitation(String token);
    Invitation getInvitation(String token);
    void declineInvitation(String token);
}
