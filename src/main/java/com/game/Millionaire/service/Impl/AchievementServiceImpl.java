package com.game.Millionaire.service.Impl;

import com.game.Millionaire.dto.request.AchievementRequest;
import com.game.Millionaire.dto.response.AchievementResponse;
import com.game.Millionaire.exception.EntityNotFoundException;
import com.game.Millionaire.mapper.AchievementMapper;
import com.game.Millionaire.model.Achievement;
import com.game.Millionaire.repository.AchievementRepository;
import com.game.Millionaire.service.AchievementService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AchievementServiceImpl implements AchievementService {

    private final AchievementRepository achievementRepository;
    private final AchievementMapper achievementMapper;
    private static final String ACHIEVEMENT_NOT_FOUND_ERROR_MSG = "The Achievement with title {0} not found";

    @Override
    public AchievementResponse createAchievement(@NotNull AchievementRequest achievementRequest) {
        Achievement achievement = achievementMapper.toEntity(achievementRequest);
        return achievementMapper.toDTO(achievementRepository.save(achievement));
    }

    @Override
    public AchievementResponse updateAchievement(@NotNull AchievementRequest achievementRequest) {
        Achievement achievement = achievementMapper.toEntity(achievementRequest);
        return achievementMapper.toDTO(achievementRepository.save(achievement));
    }

    @Override
    public void deleteAchievement(@NotNull UUID id) {
        achievementRepository.deleteById(id);
    }

    @Override
    public List<AchievementResponse> getAllAchievements() {
        List<Achievement> achievements = achievementRepository.findAll();

        return achievements.stream()
                .map(achievementMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AchievementResponse getAchievementByTitle(String title) {
        Achievement achievement = achievementRepository.getByTitle(title).orElseThrow(() -> new EntityNotFoundException(MessageFormat.format(ACHIEVEMENT_NOT_FOUND_ERROR_MSG, title)));
        return achievementMapper.toDTO(achievement);
    }
}