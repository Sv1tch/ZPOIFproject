package com.svich.testProject.group.service;

import com.svich.testProject.group.dto.request.AddMemberRequest;
import com.svich.testProject.group.dto.request.CreateGroupRequest;
import com.svich.testProject.group.dto.response.GroupResponse;

import java.util.List;

public interface ExpenseGroupService {
    GroupResponse createGroup(Long creatorId, CreateGroupRequest request);
    GroupResponse addMember(Long groupId, AddMemberRequest request);
    GroupResponse getGroupById(Long groupId);
    List<GroupResponse> findUserGroups(Long userId);
    void removeMember(Long groupId, Long userId);
}

