package com.svich.testProject.invitation.service;

import com.svich.testProject.invitation.entity.Invitation;
import com.svich.testProject.invitation.response.SendInvitationResponse;

public interface InvitationService {

    SendInvitationResponse addInvitation(long userId, long groupId, String InvitedUserEmail);
}
