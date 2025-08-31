package com.game.Millionaire.controller;

import com.game.Millionaire.dto.request.TokenRequest;
import com.game.Millionaire.dto.request.UserLoginRequest;
import com.game.Millionaire.dto.request.UserRegistrationRequest;
import com.game.Millionaire.dto.response.TokenResponse;
import com.game.Millionaire.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<TokenResponse> signup(@RequestBody @Valid UserRegistrationRequest userRegistrationRequest) {
        TokenResponse token = userService.register(userRegistrationRequest);
        return ResponseEntity.ok(token);
    }


    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody @Valid UserLoginRequest userLoginRequest) {
        TokenResponse token = userService.login(userLoginRequest);
        return ResponseEntity.ok(token);
    }
}
