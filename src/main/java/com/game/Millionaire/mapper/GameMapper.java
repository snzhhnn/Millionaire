package com.game.Millionaire.mapper;

import com.game.Millionaire.dto.request.CreateGameRequest;
import com.game.Millionaire.dto.response.CreateGameResponse;
import com.game.Millionaire.model.Game;
import org.springframework.stereotype.Component;

@Component
public class GameMapper {
    public CreateGameResponse toDTO(Game game) {
        if (game == null) {
            return null;
        }

        return CreateGameResponse.builder()
                .id(game.getId())
                .startDate(game.getStartDate())
                .winningAmount(game.getWinningAmount())
                .build();
    }

    public Game toEntity(CreateGameRequest createGameRequest) {
        if (createGameRequest == null) {
            return null;
        }

        return Game.builder()
                .id(createGameRequest.getId())
                .startDate(createGameRequest.getStartDate())
                .winningAmount(createGameRequest.getWinningAmount())
                .build();
    }
}