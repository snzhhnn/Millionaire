package com.game.Millionaire.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class AchievementResponse {
    private UUID id;
    private String title;
    private String description;
}
