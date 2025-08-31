package com.game.Millionaire.repository;

import com.game.Millionaire.model.RefreshToken;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {
    Optional<RefreshToken> findByUserId(@NonNull UUID userId);
    Optional<RefreshToken> findByToken(@NonNull UUID token);
}