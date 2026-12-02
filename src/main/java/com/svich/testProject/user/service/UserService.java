package com.svich.testProject.user.service;

import com.svich.testProject.user.dto.request.CreateUserRequest;
import com.svich.testProject.user.dto.request.UpdateUserRequest;
import com.svich.testProject.user.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse create(CreateUserRequest request);
    UserResponse findById(Long id);
    List<UserResponse> findAll();
    UserResponse updateById(UpdateUserRequest request, Long id);
    void deactivate(Long id);
}
