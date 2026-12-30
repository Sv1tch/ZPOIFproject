package com.svich.testProject.invitation.service.impl;

import com.svich.testProject.EmailSender.EmailSenderService;
import com.svich.testProject.common.exception.ForbiddenException;
import com.svich.testProject.group.dto.request.AddMemberRequest;
import com.svich.testProject.group.dto.response.GroupResponse;
import com.svich.testProject.group.entity.ExpenseGroup;
import com.svich.testProject.group.exception.GroupNotFoundException;
import com.svich.testProject.group.exception.UserAlreadyExistsInGroupException;
import com.svich.testProject.group.exception.WrongGroupOwnerException;
import com.svich.testProject.group.repository.ExpenseGroupRepository;
import com.svich.testProject.group.repository.GroupMemberRepository;
import com.svich.testProject.group.service.ExpenseGroupService;
import com.svich.testProject.invitation.InvitationStatus;
import com.svich.testProject.invitation.entity.Invitation;
import com.svich.testProject.invitation.exceptions.InvalidInvitationException;
import com.svich.testProject.invitation.exceptions.InvitationExpiredException;
import com.svich.testProject.invitation.exceptions.InvitationNotFoundException;
import com.svich.testProject.invitation.repository.InvitationRepository;
import com.svich.testProject.invitation.response.InvitationResponse;
import com.svich.testProject.invitation.service.InvitationService;
import com.svich.testProject.user.exception.UserNotFoundException;
import com.svich.testProject.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.svich.testProject.user.entity.User;

import java.time.LocalDateTime;
import java.util.UUID;


@Service
public class InvitationServiceImpl implements InvitationService {
    private final InvitationRepository invitationRepository;
    private final UserRepository userRepository;
    private final ExpenseGroupRepository expenseGroupRepository;
    private final GroupMemberRepository groupMemberRepository;
    private final ExpenseGroupService expenseGroupService;
    private final EmailSenderService emailSenderService;

    public InvitationServiceImpl(InvitationRepository invitationRepository,
                                 UserRepository userRepository,
                                 ExpenseGroupRepository expenseGroupRepository,
                                 GroupMemberRepository groupMemberRepository,
                                 ExpenseGroupService expenseGroupService,
                                 EmailSenderService emailSenderService) {
        this.invitationRepository = invitationRepository;
        this.userRepository = userRepository;
        this.expenseGroupRepository = expenseGroupRepository;
        this.groupMemberRepository = groupMemberRepository;
        this.expenseGroupService = expenseGroupService;
        this.emailSenderService = emailSenderService;
    }

    @Override
    @Transactional
    public InvitationResponse addInvitation(long ownerUserId, long groupId, String invitedUserEmail){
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
        invitation.setToken(UUID.randomUUID().toString());
        invitationRepository.save(invitation);

        var groupName = invitation.getGroup().getName();

        emailSenderService.sendInvitation(invitedUserEmail, invitation.getToken(), groupName);

        return new InvitationResponse(invitation.getId(), invitedUserEmail, invitation.getCreatedAt(),
                invitation.getExpiresAt(), invitation.getStatus());
    }

    @Override
    @Transactional
    public GroupResponse acceptInvitation(String token){

        var invitation = findActiveInvitation(token);

        // we will have to move user here to create an account
        var user = userRepository.findByEmail(invitation.getEmail()).orElseThrow(() ->
                new UserNotFoundException("User not found"));

        if(!user.getEmail().equalsIgnoreCase(invitation.getEmail())){
            throw new ForbiddenException("Mail not found in an invitation");
        }

        invitation.setStatus(InvitationStatus.ACCEPTED);

        var groupId =  invitation.getGroup().getId();

        AddMemberRequest addMemberRequest = new AddMemberRequest();
        addMemberRequest.setUserId(user.getId());
        invitation.setStatus(InvitationStatus.ACCEPTED);
        invitationRepository.save(invitation);

        return expenseGroupService.addMember(groupId, addMemberRequest);
    }


    @Override
    public Invitation getInvitation(String token) {
        return findActiveInvitation(token);
    }

    @Override
    @Transactional
    public void declineInvitation(String token) {
        var invitation = findActiveInvitation(token);
        invitation.setStatus(InvitationStatus.CANCELED);
        invitationRepository.save(invitation);
    }


    private Invitation findActiveInvitation(String token){
        var invitation = invitationRepository.findByToken(token).orElseThrow(() ->
                new InvitationNotFoundException("Invitation not found"));

        if(!invitation.getStatus().equals(InvitationStatus.PENDING)){
            throw new InvalidInvitationException("Invitation is no longer active");
        }

        if(invitation.getExpiresAt().isBefore(LocalDateTime.now())){
            throw new InvitationExpiredException("Invitation expired");
        }
        return invitation;
    }
}
