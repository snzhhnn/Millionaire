package com.game.Millionaire.service;

import com.game.Millionaire.dto.request.AchievementRequest;
import com.game.Millionaire.dto.response.AchievementResponse;

import java.util.List;
import java.util.UUID;


public interface AchievementService {
    AchievementResponse createAchievement(AchievementRequest achievementRequest);
    AchievementResponse updateAchievement(AchievementRequest achievementRequest);
    void deleteAchievement(UUID id);
    List<AchievementResponse> getAllAchievements();
    AchievementResponse getAchievementByTitle(String title);
}
