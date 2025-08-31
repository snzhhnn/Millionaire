package com.game.Millionaire.controller;

import com.game.Millionaire.dto.request.TokenRequest;
import com.game.Millionaire.dto.response.TokenResponse;
import com.game.Millionaire.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/tokens")
@RequiredArgsConstructor
public class TokenController {

    private final RefreshTokenService refreshTokenService;

    @PostMapping
    public ResponseEntity<TokenResponse> refreshToken(@RequestBody TokenRequest tokenRequest) {
        TokenResponse newToken = refreshTokenService.updateAccessAndRefreshToken(tokenRequest);
        return ResponseEntity.ok(newToken);
    }
}
