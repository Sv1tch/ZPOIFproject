package com.svich.testProject.group.controller;

import com.svich.testProject.group.dto.request.AddMemberRequest;
import com.svich.testProject.group.dto.request.CreateGroupRequest;
import com.svich.testProject.group.dto.response.GroupResponse;
import com.svich.testProject.group.service.ExpenseGroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class ExpenseGroupController {

    private final ExpenseGroupService expenseGroupService;

    @PostMapping
    public ResponseEntity<GroupResponse> createGroup(@RequestParam Long creatorId, @Valid @RequestBody CreateGroupRequest request){
        GroupResponse response = expenseGroupService.createGroup(creatorId, request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{groupId}")
    public ResponseEntity<GroupResponse> getGroupById(@PathVariable Long groupId){
        GroupResponse response = expenseGroupService.getGroupById(groupId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<GroupResponse>> findUserGroups(@PathVariable Long userId){
        List<GroupResponse> responses = expenseGroupService.findUserGroups(userId);

        return new ResponseEntity<>(responses, HttpStatus.OK);
    }

    @PostMapping("/{groupId}/members")
    public ResponseEntity<GroupResponse> addMember(@PathVariable Long groupId, @Valid @RequestBody AddMemberRequest request){
        GroupResponse response = expenseGroupService.addMember(groupId, request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{groupId}/members/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeMember(@PathVariable Long groupId, @PathVariable Long userId){
        expenseGroupService.removeMember(groupId, userId);
    }
}
