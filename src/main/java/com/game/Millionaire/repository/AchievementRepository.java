package com.game.Millionaire.repository;

import com.game.Millionaire.model.Achievement;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AchievementRepository extends JpaRepository<Achievement, UUID> {
    void deleteById(@NonNull UUID id);
    Optional<Achievement> getByTitle(@NonNull String title);
}