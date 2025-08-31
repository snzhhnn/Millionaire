package com.game.Millionaire.service.Impl;

import com.game.Millionaire.dto.response.TokenResponse;
import com.game.Millionaire.dto.response.UserResponseDTO;
import com.game.Millionaire.dto.request.UserLoginRequest;
import com.game.Millionaire.dto.request.UserRegistrationRequest;
import com.game.Millionaire.exception.*;
import com.game.Millionaire.mapper.UserMapper;
import com.game.Millionaire.model.Role;
import com.game.Millionaire.model.User;
import com.game.Millionaire.repository.UserRepository;
import com.game.Millionaire.service.RefreshTokenService;
import com.game.Millionaire.service.UserService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final RefreshTokenService refreshTokenService;
    private static final String USER_NOT_FOUND_ERROR_MSG = "The user with id {0} not found";
    private static final String INVALID_USERNAME_OR_PASSWORD_ERROR_MSG = "Invalid password or username ";
    private static final String USER_EXISTS_ERROR_MSG = "User with username {0} or email {1} already exists";

    @Override
    public TokenResponse login(UserLoginRequest userLoginRequest) {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userLoginRequest.getUsername(), userLoginRequest.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(authentication);
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException(INVALID_USERNAME_OR_PASSWORD_ERROR_MSG);
        }

        return refreshTokenService.getTokenDTO(authentication);
    }

    @Override
    public TokenResponse register(@NotNull UserRegistrationRequest userRegistrationRequest) {
        Optional<User> registeredUser = userRepository.getByUsernameOrEmail(userRegistrationRequest.getUsername(), userRegistrationRequest.getEmail());

        if (registeredUser.isPresent()) {
            throw new UserExistsException(MessageFormat.format(USER_EXISTS_ERROR_MSG, registeredUser.get().getUsername(), registeredUser.get().getEmail()));
        }
        saveUser(userRegistrationRequest);

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userRegistrationRequest.getUsername(), userRegistrationRequest.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        return refreshTokenService.createAccessAndRefreshToken(authentication);
    }

    @Override
    public User getUserById(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(MessageFormat.format(USER_NOT_FOUND_ERROR_MSG, id)));
    }

    @Override
    public UserResponseDTO updateUser(@NotNull UserResponseDTO userResponseDTO) {
        userRepository.findById(userResponseDTO.getId()).orElseThrow(() -> new EntityNotFoundException(MessageFormat.format(USER_NOT_FOUND_ERROR_MSG, userResponseDTO.getId())));
        return userMapper.toDTO(userRepository.save(userMapper.toEntity(userResponseDTO)));
    }

    @Override
    public void deleteUserById(@NotNull UUID id) {
        userRepository.deleteById(id);
    }

    private void saveUser(UserRegistrationRequest userRegistrationRequest) {
        String hashed = passwordEncoder.encode(userRegistrationRequest.getPassword());
        User user = userMapper.toEntity(userRegistrationRequest);
        user.setPassword(hashed.getBytes());
        user.setRole(Role.USER);
        userRepository.save(user);
    }
}