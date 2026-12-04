package com.svich.testProject.group.mapper;

import com.svich.testProject.group.dto.request.CreateGroupRequest;
import com.svich.testProject.group.dto.response.GroupMemberResponse;
import com.svich.testProject.group.dto.response.GroupResponse;
import com.svich.testProject.group.entity.ExpenseGroup;
import com.svich.testProject.group.entity.GroupMember;
import com.svich.testProject.user.entity.User;
import com.svich.testProject.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GroupMapper {

    private final UserMapper userMapper;

    public GroupMemberResponse toMemberResponse(GroupMember member){
        GroupMemberResponse response = new GroupMemberResponse();

        response.setId(member.getId());
        response.setUser(userMapper.toSummaryResponse(member.getUser()));
        response.setRole(member.getRole());
        response.setJoinedAt(member.getCreatedAt());

        return response;
    }

    public GroupResponse toResponse(ExpenseGroup group, List<GroupMember> members){
        GroupResponse response = new GroupResponse();

        response.setId(group.getId());
        response.setName(group.getName());
        response.setDescription(group.getDescription());
        response.setBaseCurrency(group.getBaseCurrency());
        response.setCreatedBy(userMapper.toSummaryResponse(group.getCreatedBy()));
        response.setActive(group.isActive());
        response.setCreatedAt(group.getCreatedAt());
        response.setMembers(members.stream().map(this::toMemberResponse).toList());

        return response;
    }

    public ExpenseGroup toEntity(CreateGroupRequest createGroupRequest, User creator){
        String currency = (createGroupRequest.getBaseCurrency() == null || createGroupRequest.getBaseCurrency().isBlank())
            ? "PLN"
            : createGroupRequest.getBaseCurrency().trim().toUpperCase();

        ExpenseGroup expenseGroup = new ExpenseGroup();

        expenseGroup.setName(createGroupRequest.getName());
        expenseGroup.setDescription(createGroupRequest.getDescription());
        expenseGroup.setBaseCurrency(currency);
        expenseGroup.setCreatedBy(creator);

        return expenseGroup;
    }

    public GroupMember toMember(ExpenseGroup group, User user){
        GroupMember member = new GroupMember();

        member.setGroup(group);
        member.setUser(user);

        return member;
    }
}
