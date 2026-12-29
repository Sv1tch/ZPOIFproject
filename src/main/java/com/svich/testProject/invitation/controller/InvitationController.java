package com.svich.testProject.invitation.controller;

import com.svich.testProject.group.dto.response.GroupResponse;
import com.svich.testProject.invitation.request.SendInvitationRequest;
import com.svich.testProject.invitation.response.InvitationResponse;
import com.svich.testProject.invitation.service.InvitationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Locale;

@Controller
public class InvitationController {
    private final InvitationService invitationService;

    public InvitationController(InvitationService invitationService) {
        this.invitationService = invitationService;
    }

    @PostMapping("invite/{groupId}")
    public ResponseEntity<InvitationResponse> sendInvitation(@PathVariable long groupId,
                   @Valid @RequestBody SendInvitationRequest sendInvitationRequest){
        // so that emails written with upper case letters are treated as emails with lower case letters
        var email = sendInvitationRequest.getEmail().trim().toLowerCase(Locale.ROOT);
        var groupOwnerId = sendInvitationRequest.getUserId();
        var invitation = invitationService.addInvitation(groupOwnerId, groupId, email);

        return ResponseEntity.ok(invitation);
    }

    @PostMapping("invite/accept/{token}")
    public ResponseEntity<GroupResponse> acceptInvitation(@PathVariable String token,
                                                          @RequestParam long userId
                                                          ){
        var response = invitationService.acceptInvitation(token, userId);
        return ResponseEntity.ok(response);
    }
}
