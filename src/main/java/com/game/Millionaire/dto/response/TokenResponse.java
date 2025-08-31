package com.game.Millionaire.dto.response;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class TokenResponse {
    @NotBlank
    private String accessToken;
    @NotBlank
    private UUID refreshToken;
}
