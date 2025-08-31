package com.game.Millionaire.repository;

import com.game.Millionaire.model.Game;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface GameRepository extends JpaRepository<Game, UUID> {
    void deleteById(@NonNull UUID id);
}