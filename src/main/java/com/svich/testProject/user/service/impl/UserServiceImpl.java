package com.svich.testProject.user.service.impl;

import com.svich.testProject.user.dto.request.CreateUserRequest;
import com.svich.testProject.user.dto.request.UpdateUserRequest;
import com.svich.testProject.user.dto.response.UserResponse;
import com.svich.testProject.user.entity.User;
import com.svich.testProject.user.exception.UserAlreadyExistsException;
import com.svich.testProject.user.exception.UserNotFoundException;
import com.svich.testProject.user.mapper.UserMapper;
import com.svich.testProject.user.repository.UserRepository;
import com.svich.testProject.user.service.UserService;
import com.svich.testProject.wallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;

    private final WalletService walletService;

    @Transactional
    @Override
    public UserResponse create(CreateUserRequest request){

        if(userRepository.existsByEmail(request.getEmail())){
            throw new UserAlreadyExistsException("User with email " + request.getEmail() + " already exists"); // need to create an exceptionHandler
        }

        User user = userMapper.toEntity(request);

        User savedUser = userRepository.save(user);
        walletService.createWalletForUser(savedUser);

        return userMapper.toResponse(savedUser);
    }

    @Transactional(readOnly = true)
    @Override
    public UserResponse findById(Long userId){
        return userMapper.toResponse(findUserById(userId));
    }

    @Transactional(readOnly = true)
    @Override
    public List<UserResponse> findAll(){
        List<User> users = userRepository.findAll();

        return users.stream().map(userMapper::toResponse).toList();
    }

    @Transactional
    @Override
    public UserResponse updateById(UpdateUserRequest updateUserRequest, Long userId){
        User user = findUserById(userId);

        if(!user.getEmail().equals(updateUserRequest.getEmail()) && userRepository.existsByEmail(updateUserRequest.getEmail())){
            throw new UserAlreadyExistsException("User with email " + updateUserRequest.getEmail() + " already exists");
        }

        userMapper.updateEntity(updateUserRequest, user);

        User saveUser = userRepository.save(user);

        return userMapper.toResponse(saveUser);
    }

    @Transactional
    @Override
    public void deactivate(Long userId){
        User user = findUserById(userId);
        user.setActive(false);
    }

    private User findUserById(Long userId){
        return userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User with id " + userId + " not found"));
    }
}
