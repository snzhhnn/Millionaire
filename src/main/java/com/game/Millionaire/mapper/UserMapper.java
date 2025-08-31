package com.game.Millionaire.mapper;

import com.game.Millionaire.dto.response.UserResponseDTO;
import com.game.Millionaire.dto.request.UserRegistrationRequest;
import com.game.Millionaire.model.User;
import org.springframework.stereotype.Component;


@Component
public class UserMapper {

    public UserResponseDTO toDTO(User user) {
        if (user == null) {
            return null;
        }

        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .password(user.getPassword())
                .email(user.getEmail())
                .build();
    }

    public User toEntity(UserRegistrationRequest userRegistrationRequest) {
        if (userRegistrationRequest == null) {
            return null;
        }

        return User.builder()
                .username(userRegistrationRequest.getUsername())
                .email(userRegistrationRequest.getEmail())
                .build();
    }

    public User toEntity(UserResponseDTO userResponseDTO) {
        if (userResponseDTO == null) {
            return null;
        }

        return User.builder()
                .id(userResponseDTO.getId())
                .username(userResponseDTO.getUsername())
                .password(userResponseDTO.getPassword())
                .email(userResponseDTO.getEmail())
                .build();
    }
}
