package com.game.Millionaire.service;

import com.game.Millionaire.dto.request.TokenRequest;
import com.game.Millionaire.dto.response.TokenResponse;
import com.game.Millionaire.dto.response.UserResponseDTO;
import com.game.Millionaire.dto.request.UserLoginRequest;
import com.game.Millionaire.dto.request.UserRegistrationRequest;
import com.game.Millionaire.model.User;

import java.util.UUID;

public interface UserService {
    TokenResponse login(UserLoginRequest userLoginRequest);
    TokenResponse register(UserRegistrationRequest userRegistrationRequest);
    User getUserById(UUID id);
    UserResponseDTO updateUser(UserResponseDTO userResponseDTO);
    void deleteUserById(UUID id);
}