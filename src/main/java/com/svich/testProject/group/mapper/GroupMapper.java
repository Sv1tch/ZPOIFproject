package com.svich.testProject.group.mapper;

import com.svich.testProject.group.dto.response.GroupMemberResponse;
import com.svich.testProject.group.dto.response.GroupResponse;
import com.svich.testProject.group.entity.ExpenseGroup;
import com.svich.testProject.group.entity.GroupMember;
import com.svich.testProject.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GroupMapper {

    private final UserMapper userMapper;

    GroupMemberResponse toMemberResponse(GroupMember member){
        GroupMemberResponse response = new GroupMemberResponse();

        response.setId(member.getId());
        response.setUser(userMapper.toSummaryResponse(member.getUser()));
        response.setRole(member.getRole());
        response.setJoinedAt(member.getCreatedAt());

        return response;
    }

    GroupResponse toResponse(ExpenseGroup group, List<GroupMember> members){
        GroupResponse response = new GroupResponse();

        response.setId(group.getId());
        response.setName(group.getName());
        response.setDescription(group.getDescription());
        response.setBaseCurrency(group.getBaseCurrency());
        response.setCreatedBy(userMapper.toSummaryResponse(group.getCreatedBy()));
        response.setActive(group.isActive());
        response.setCreatedAt(group.getCreatedAt());

        return response;
    }
}
