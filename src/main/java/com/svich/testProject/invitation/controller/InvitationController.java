package com.svich.testProject.invitation.controller;

import com.svich.testProject.group.dto.response.GroupResponse;
import com.svich.testProject.invitation.request.SendInvitationRequest;
import com.svich.testProject.invitation.response.InvitationResponse;
import com.svich.testProject.invitation.service.InvitationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("invite/{token}")
    public String getInvitation(@PathVariable String token,
                                Model model){

        // Model passes the data to the invitation.html
        model.addAttribute("invitation", invitationService.getInvitation(token));
        return "invitation";
    }

    @PostMapping("invite/accept/{token}")
    public ResponseEntity<GroupResponse> acceptInvitation(@PathVariable String token
    ){
        var response = invitationService.acceptInvitation(token);
        return ResponseEntity.ok(response);
    }

    @PostMapping("invite/decline/{token}")
    public String declineInvitation(@PathVariable String token){
        invitationService.declineInvitation(token);
        return "invitation-declined";
    }
}
