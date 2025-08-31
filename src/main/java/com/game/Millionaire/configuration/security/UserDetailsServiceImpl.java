package com.game.Millionaire.configuration.security;

import com.game.Millionaire.exception.EntityNotFoundException;
import com.game.Millionaire.model.User;
import com.game.Millionaire.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import java.text.MessageFormat;

@Component
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    private static final String INVALID_USERNAME_ERROR_MSG = "User with username {0} doesn't exist";

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) {
        User user = userRepository.getByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException(MessageFormat.format(INVALID_USERNAME_ERROR_MSG, username)));
        return UserDetailsImpl.build(user);
    }
}
