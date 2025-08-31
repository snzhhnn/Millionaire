package com.game.Millionaire.service;

import com.game.Millionaire.dto.request.QuestionDTO;
import com.game.Millionaire.dto.response.QuestionResponse;

import java.util.List;
import java.util.UUID;

public interface QuestionService {
    QuestionResponse createQuestion(QuestionDTO questionDTO);
    QuestionResponse updateQuestion(QuestionDTO questionDTO);
    void deleteQuestion(UUID id);
    QuestionResponse changeQuestion(Integer level, List<QuestionDTO> questions);
    List<QuestionResponse> getQuestionsForGame();
    List<QuestionResponse> getQuestionsByLevel(Integer level);
}
