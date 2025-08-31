package com.game.Millionaire.controller;

import com.game.Millionaire.dto.request.CreateGameRequest;
import com.game.Millionaire.dto.response.CreateGameResponse;
import com.game.Millionaire.dto.response.QuestionResponse;
import com.game.Millionaire.service.GameService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@RestController
@RequestMapping("/api/v1/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @PostMapping
    public ResponseEntity<List<QuestionResponse>> startGame(@RequestBody CreateGameRequest createGameRequest) {
        List<QuestionResponse> questions = gameService.createGame(createGameRequest);
        return ResponseEntity.ok(questions);
    }

    @PutMapping
    public ResponseEntity<CreateGameResponse> updateGame(@RequestBody CreateGameRequest createGameRequest) {
        CreateGameResponse game = gameService.updateGame(createGameRequest);
        return ResponseEntity.ok(game);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteGame(@RequestBody CreateGameRequest createGameRequest) {
        gameService.deleteGame(createGameRequest.getId());
        return ResponseEntity.ok("Game deleted");
    }
}
