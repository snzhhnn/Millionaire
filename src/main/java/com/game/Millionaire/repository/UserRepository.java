package com.game.Millionaire.repository;

import com.game.Millionaire.model.User;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findById(@NonNull UUID id);
    Optional<User> getByUsername(@NonNull String username);
    Optional<User> getByUsernameOrEmail(@NonNull String username, @NonNull String email);
}