package com.game.Millionaire.service;

import com.game.Millionaire.dto.request.TokenRequest;
import com.game.Millionaire.dto.response.TokenResponse;
import com.game.Millionaire.model.RefreshToken;
import org.springframework.security.core.Authentication;

public interface AccessTokenService {
    TokenResponse createAccessToken(Authentication authentication, RefreshToken refreshToken);
    TokenResponse refreshAccessToken(RefreshToken refreshToken, String username);
}
