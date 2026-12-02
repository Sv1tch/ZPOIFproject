package com.svich.testProject.user.controller;

import com.svich.testProject.user.dto.request.CreateUserRequest;
import com.svich.testProject.user.dto.request.UpdateUserRequest;
import com.svich.testProject.user.dto.response.UserResponse;
import com.svich.testProject.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody CreateUserRequest createUserRequest){
        UserResponse response = userService.create(createUserRequest);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> findById(@PathVariable Long userId){
        UserResponse response = userService.findById(userId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> findAll(){
        List<UserResponse> response = userService.findAll();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserResponse> updateById(@PathVariable Long userId, @Valid @RequestBody UpdateUserRequest updateUserRequest){
        UserResponse response = userService.updateById(updateUserRequest, userId);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivate(@PathVariable Long userId){
        userService.deactivate(userId);
    }
}
