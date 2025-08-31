package com.game.Millionaire.dto.request;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class AchievementRequest {
    private String title;
    private String description;
}
