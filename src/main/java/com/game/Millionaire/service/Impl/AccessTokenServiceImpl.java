package com.game.Millionaire.service.Impl;

import com.game.Millionaire.configuration.security.JwtCore;
import com.game.Millionaire.dto.response.TokenResponse;
import com.game.Millionaire.model.RefreshToken;

import com.game.Millionaire.service.AccessTokenService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccessTokenServiceImpl implements AccessTokenService {

    private final UserDetailsService userDetailsService;
    private final JwtCore jwtCore;

    @Override
    public TokenResponse createAccessToken(Authentication authentication, RefreshToken refreshToken) {
        String token = jwtCore.generateToken(authentication);

        return TokenResponse.builder()
                .accessToken(token)
                .refreshToken(refreshToken.getToken())
                .build();
    }

    @Override
    public TokenResponse refreshAccessToken(RefreshToken refreshToken, String username) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String newToken = jwtCore.generateToken(authentication);
        return TokenResponse.builder()
                .accessToken(newToken)
                .refreshToken(refreshToken.getToken())
                .build();
    }
}
