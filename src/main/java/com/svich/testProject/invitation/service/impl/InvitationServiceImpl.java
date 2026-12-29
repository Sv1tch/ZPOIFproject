package com.svich.testProject.invitation.service.impl;

import com.svich.testProject.group.entity.ExpenseGroup;
import com.svich.testProject.group.exception.GroupNotFoundException;
import com.svich.testProject.group.exception.UserAlreadyExistsInGroupException;
import com.svich.testProject.group.exception.WrongGroupOwnerException;
import com.svich.testProject.group.repository.ExpenseGroupRepository;
import com.svich.testProject.group.repository.GroupMemberRepository;
import com.svich.testProject.invitation.InvitationStatus;
import com.svich.testProject.invitation.entity.Invitation;
import com.svich.testProject.invitation.repository.InvitationRepository;
import com.svich.testProject.invitation.request.SendInvitationRequest;
import com.svich.testProject.invitation.response.SendInvitationResponse;
import com.svich.testProject.invitation.service.InvitationService;
import com.svich.testProject.user.exception.UserNotFoundException;
import com.svich.testProject.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.svich.testProject.user.entity.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;


@Service
public class InvitationServiceImpl implements InvitationService {
    private final InvitationRepository invitationRepository;
    private final UserRepository userRepository;
    private final ExpenseGroupRepository expenseGroupRepository;
    private final GroupMemberRepository groupMemberRepository;
    public InvitationServiceImpl(InvitationRepository invitationRepository,
                                 UserRepository userRepository,
                                 ExpenseGroupRepository expenseGroupRepository,
                                 GroupMemberRepository groupMemberRepository) {
        this.invitationRepository = invitationRepository;
        this.userRepository = userRepository;
        this.expenseGroupRepository = expenseGroupRepository;
        this.groupMemberRepository = groupMemberRepository;
    }
    public SendInvitationResponse addInvitation(long ownerUserId, long groupId, String invitedUserEmail){
        Invitation invitation = new Invitation();

        User owner = userRepository.findById(ownerUserId)
                .orElseThrow(() -> new UserNotFoundException("Group owner not found"));

        if(invitedUserEmail.equalsIgnoreCase(owner.getEmail())){
            throw new  UserAlreadyExistsInGroupException("Owner can't be invited to its own group");
        }

        ExpenseGroup group = expenseGroupRepository.findById(groupId)
                .orElseThrow(() -> new GroupNotFoundException("Invitation group not found"));

        if(group.getCreatedBy().getId() != ownerUserId){
            throw new WrongGroupOwnerException("Wrong group owner");
        }

        userRepository.findByEmailIgnoreCase(invitedUserEmail).ifPresent(invitedUser -> {
            if (groupMemberRepository.existsByGroupIdAndUserId(groupId, invitedUser.getId())) {
                throw new UserAlreadyExistsInGroupException("User already exists in group");
            }
        });

        if(invitationRepository.existsByGroupIdAndEmailAndStatusAndExpiresAtAfter(groupId,
                invitedUserEmail,
                InvitationStatus.PENDING,
                LocalDateTime.now())){
            throw new UserAlreadyExistsInGroupException("User has already been invited");
        }


        invitation.setEmail(invitedUserEmail);
        invitation.setGroupOwner(owner);
        invitation.setStatus(InvitationStatus.PENDING);
        invitation.setExpiresAt(LocalDateTime.now().plusDays(7));
        invitation.setGroup(group);
        invitationRepository.save(invitation);

        return new SendInvitationResponse(invitation.getId(), invitedUserEmail, invitation.getCreatedAt(),
                invitation.getExpiresAt(), invitation.getStatus());
    }
}
