package com.svich.testProject.user.mapper;

import com.svich.testProject.user.dto.request.CreateUserRequest;
import com.svich.testProject.user.dto.request.UpdateUserRequest;
import com.svich.testProject.user.dto.response.UserResponse;
import com.svich.testProject.user.dto.response.UserSummaryResponse;
import com.svich.testProject.user.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(CreateUserRequest request){
        User user = new User();

        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPasswordHash(request.getPassword());

        return user;
    }

    public UserResponse toResponse(User user){
        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setActive(user.isActive());
        response.setCreatedAt(user.getCreatedAt());

        return response;
    }

    public UserSummaryResponse toSummaryResponse(User user){
        UserSummaryResponse response = new UserSummaryResponse();

        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());

        return response;
    }

    public void updateEntity(UpdateUserRequest request, User user){
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
    }
}
