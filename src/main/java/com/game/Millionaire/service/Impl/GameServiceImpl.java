package com.game.Millionaire.service.Impl;

import com.game.Millionaire.dto.request.CreateGameRequest;
import com.game.Millionaire.dto.response.CreateGameResponse;
import com.game.Millionaire.dto.response.QuestionResponse;
import com.game.Millionaire.exception.EntityNotFoundException;
import com.game.Millionaire.mapper.GameMapper;
import com.game.Millionaire.model.Game;
import com.game.Millionaire.model.User;
import com.game.Millionaire.repository.GameRepository;
import com.game.Millionaire.repository.UserRepository;
import com.game.Millionaire.service.GameService;
import com.game.Millionaire.service.QuestionService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;
    private final UserRepository userRepository;
    private final QuestionService questionService;
    private final GameMapper gameMapper;
    private static final String USER_NOT_FOUND_ERROR_MSG = "The user with username {0} not found";

    @Override
    public List<QuestionResponse> createGame(@NotNull CreateGameRequest createGameRequest) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.getByUsername(username).orElseThrow(() -> new EntityNotFoundException(MessageFormat.format(USER_NOT_FOUND_ERROR_MSG, username)));
        Game game = gameMapper.toEntity(createGameRequest);
        game.setUser(user);
        gameRepository.save(game);
        return questionService.getQuestionsForGame();
    }

    @Override
    public CreateGameResponse updateGame(@NotNull CreateGameRequest createGameRequest) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.getByUsername(username).orElseThrow(() -> new EntityNotFoundException(MessageFormat.format(USER_NOT_FOUND_ERROR_MSG, username)));;
        Game game = gameMapper.toEntity(createGameRequest);
        game.setUser(user);

        return gameMapper.toDTO(gameRepository.save(game));
    }

    @Override
    public void deleteGame(@NotNull UUID id) {
        gameRepository.deleteById(id);
    }

    @Override
    public List<CreateGameResponse> getAllGamesByPage(Pageable pageable) {
        List<Game> games = gameRepository.findAll(pageable).getContent();

        return games.stream()
                .map(gameMapper::toDTO)
                .collect(Collectors.toList());
    }
}