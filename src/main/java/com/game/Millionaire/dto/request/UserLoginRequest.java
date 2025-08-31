package com.game.Millionaire.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserLoginRequest {
    @NotNull
    @Size(min = 6, max = 30)
    private String username;
    @NotNull
    @Size(min = 6, max = 40)
    private String password;
}
