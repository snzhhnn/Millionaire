package com.game.Millionaire.service;

import com.game.Millionaire.dto.request.CreateGameRequest;
import com.game.Millionaire.dto.response.CreateGameResponse;
import com.game.Millionaire.dto.response.QuestionResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface GameService {
    List<QuestionResponse> createGame(CreateGameRequest createGameRequest);
    CreateGameResponse updateGame(CreateGameRequest createGameRequest);
    void deleteGame(UUID id);
    List<CreateGameResponse> getAllGamesByPage(Pageable pageable);
}
