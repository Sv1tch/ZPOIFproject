package com.svich.testProject.group.service.impl;

import com.svich.testProject.group.dto.request.AddMemberRequest;
import com.svich.testProject.group.dto.request.CreateGroupRequest;
import com.svich.testProject.group.dto.response.GroupResponse;
import com.svich.testProject.group.entity.ExpenseGroup;
import com.svich.testProject.group.entity.GroupMember;
import com.svich.testProject.group.entity.GroupRole;
import com.svich.testProject.group.exception.GroupNotFoundException;
import com.svich.testProject.group.exception.GroupOwnerDeleteException;
import com.svich.testProject.group.exception.UserAlreadyExistsInGroupException;
import com.svich.testProject.group.exception.UserNotFoundInGroupException;
import com.svich.testProject.group.mapper.GroupMapper;
import com.svich.testProject.group.repository.ExpenseGroupRepository;
import com.svich.testProject.group.repository.GroupMemberRepository;
import com.svich.testProject.group.service.ExpenseGroupService;
import com.svich.testProject.user.entity.User;
import com.svich.testProject.user.exception.UserNotFoundException;
import com.svich.testProject.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseGroupServiceImpl implements ExpenseGroupService {

    private final ExpenseGroupRepository expenseGroupRepository;
    private final GroupMemberRepository groupMemberRepository;
    private final GroupMapper groupMapper;

    private final UserRepository userRepository;

    @Override
    @Transactional
    public GroupResponse createGroup(Long creatorId, CreateGroupRequest createGroupRequest){
        User creator = findUserById(creatorId);

        ExpenseGroup group = groupMapper.toEntity(createGroupRequest, creator);

        ExpenseGroup savedGroup = expenseGroupRepository.save(group);


        GroupMember member = groupMapper.toMember(savedGroup, creator);
        member.setRole(GroupRole.OWNER);
        GroupMember savedMember = groupMemberRepository.save(member);

        return groupMapper.toResponse(savedGroup, List.of(savedMember));
    }

    @Override
    @Transactional
    public GroupResponse addMember(Long groupId, AddMemberRequest request){
        ExpenseGroup group = findGroupById(groupId);

        User user = findUserById(request.getUserId());

        if(groupMemberRepository.existsByGroupIdAndUserId(group.getId(), user.getId())){
            throw new UserAlreadyExistsInGroupException("User with id " + user.getId() + " already exists in group with id " + group.getId());
        }

        GroupMember member = groupMapper.toMember(group, user);
        member.setRole(GroupRole.MEMBER);
        groupMemberRepository.save(member);

        return groupMapper.toResponse(group, groupMemberRepository.findAllByGroupId(group.getId()));
    }

    @Override
    @Transactional(readOnly = true)
    public GroupResponse getGroupById(Long groupId){
        return groupMapper.toResponse(findGroupById(groupId), groupMemberRepository.findAllByGroupId(groupId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<GroupResponse> findUserGroups(Long userId){
        findUserById(userId);

        return groupMemberRepository.findAllByUserId(userId).stream()
                .map(GroupMember::getGroup)
                .filter(ExpenseGroup::isActive)
                .map(group -> groupMapper.toResponse(
                        group,
                        groupMemberRepository.findAllByGroupId(group.getId())
                )).toList();
    }

    @Override
    @Transactional
    public void removeMember(Long groupId, Long userId){
        GroupMember member = groupMemberRepository.findByGroupIdAndUserId(groupId, userId)
                .orElseThrow(() -> new UserNotFoundInGroupException(
                        "User with id " + userId + " is not a member of group " + groupId
                ));

        if(member.getRole() == GroupRole.OWNER){
            throw new GroupOwnerDeleteException("Group owner cannot be removed from the group");
        }

        groupMemberRepository.delete(member);
    }

    private User findUserById(Long userId){
        return userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User with id " + userId + " doesn't exist"));
    }

    private ExpenseGroup findGroupById(Long groupId){
        return expenseGroupRepository.findById(groupId).orElseThrow(() -> new GroupNotFoundException("Group with id " + groupId + " doesn't exist"));
    }
}
