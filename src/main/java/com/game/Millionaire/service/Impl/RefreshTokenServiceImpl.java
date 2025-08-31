package com.game.Millionaire.service.Impl;


import com.game.Millionaire.configuration.security.UserDetailsImpl;
import com.game.Millionaire.dto.request.TokenRequest;
import com.game.Millionaire.dto.response.TokenResponse;
import com.game.Millionaire.exception.EntityNotFoundException;
import com.game.Millionaire.exception.InvalidTokenException;
import com.game.Millionaire.model.RefreshToken;
import com.game.Millionaire.model.User;
import com.game.Millionaire.repository.RefreshTokenRepository;
import com.game.Millionaire.service.AccessTokenService;
import com.game.Millionaire.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final AccessTokenService accessTokenService;
    private static final String TOKEN_NOT_FOUND_ERROR_MSG = "User is not registered. Please, registered first.";
    private static final String INVALID_TOKEN_ERROR_MSG = "User is expired. Please login.";
    @Value("${game.jwtRefreshExpiration}")
    private int jwtRefreshExpiration;

    @Override
    public TokenResponse getTokenDTO(Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        RefreshToken foundRefreshToken = refreshTokenRepository.findByUserId(userDetails.getId()).orElseThrow(() -> new EntityNotFoundException(TOKEN_NOT_FOUND_ERROR_MSG));

        if (foundRefreshToken.getExpiration().compareTo(Instant.now()) < 0) {
            foundRefreshToken.setToken(UUID.randomUUID());
            foundRefreshToken.setExpiration(Instant.now().plusMillis(jwtRefreshExpiration));
            RefreshToken savedRefreshToken = refreshTokenRepository.save(foundRefreshToken);
            return accessTokenService.createAccessToken(authentication, savedRefreshToken);
        }

        return accessTokenService.createAccessToken(authentication, foundRefreshToken);
    }


    @Override
    public TokenResponse createAccessAndRefreshToken(Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        User user = User.builder()
                .id(userDetails.getId())
                .username(userDetails.getUsername())
                .email(userDetails.getEmail())
                .build();
        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID())
                .expiration(Instant.now().plusMillis(jwtRefreshExpiration))
                .build();
        RefreshToken savedRefreshToken = refreshTokenRepository.save(refreshToken);
        return accessTokenService.createAccessToken(authentication, savedRefreshToken);
    }

    @Override
    public TokenResponse updateAccessAndRefreshToken(TokenRequest tokenRequest) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(tokenRequest.getRefreshToken()).orElseThrow(() -> new EntityNotFoundException(TOKEN_NOT_FOUND_ERROR_MSG));
        if (refreshToken.getExpiration().compareTo(Instant.now()) < 0) {
            SecurityContextHolder.clearContext();
            throw new InvalidTokenException(INVALID_TOKEN_ERROR_MSG);
        }

        refreshToken.setToken(UUID.randomUUID());
        refreshToken.setExpiration(Instant.now().plusMillis(jwtRefreshExpiration));
        RefreshToken savedrefreshToken = refreshTokenRepository.save(refreshToken);

        User user = refreshToken.getUser();
        return accessTokenService.refreshAccessToken(savedrefreshToken, user.getUsername());
    }
}
