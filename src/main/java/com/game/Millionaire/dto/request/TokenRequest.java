package com.game.Millionaire.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class TokenRequest {
    @NotBlank
    private String accessToken;
    @NotBlank
    private UUID refreshToken;
}