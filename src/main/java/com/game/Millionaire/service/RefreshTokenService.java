package com.game.Millionaire.service;

import com.game.Millionaire.dto.request.TokenRequest;
import com.game.Millionaire.dto.response.TokenResponse;
import org.springframework.security.core.Authentication;


public interface RefreshTokenService {
    TokenResponse getTokenDTO(Authentication authentication);
    TokenResponse createAccessAndRefreshToken(Authentication authentication);
    TokenResponse updateAccessAndRefreshToken(TokenRequest tokenRequest);
}
