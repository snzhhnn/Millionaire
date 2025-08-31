package com.game.Millionaire.service;

import com.game.Millionaire.dto.request.QuestionDTO;
import com.game.Millionaire.dto.response.QuestionResponse;

import java.util.List;
import java.util.Map;

public interface HintService {
    QuestionResponse removeTwoIncorrectAnswers(QuestionDTO questionDTO);
    QuestionResponse changeQuestion(Integer level, List<QuestionDTO> questions);
    Map<String, Integer> helpFromTheAudience(QuestionDTO questionDTO);
}