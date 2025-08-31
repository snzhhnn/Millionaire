package com.game.Millionaire.mapper;

import com.game.Millionaire.dto.request.AchievementRequest;
import com.game.Millionaire.dto.response.AchievementResponse;
import com.game.Millionaire.model.Achievement;
import org.springframework.stereotype.Component;

@Component
public class AchievementMapper {

    public AchievementResponse toDTO(Achievement achievement) {
        if (achievement == null) {
            return null;
        }

        return AchievementResponse.builder()
                .id(achievement.getId())
                .title(achievement.getTitle())
                .description(achievement.getDescription())
                .build();
    }

    public Achievement toEntity(AchievementRequest achievementRequest) {
        if (achievementRequest == null) {
            return null;
        }

        return Achievement.builder()
                .title(achievementRequest.getTitle())
                .description(achievementRequest.getDescription())
                .build();
    }
}