package com.game.Millionaire.mapper;

import com.game.Millionaire.dto.request.QuestionDTO;
import com.game.Millionaire.dto.response.QuestionResponse;
import com.game.Millionaire.model.Question;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class QuestionMapper {

    public QuestionResponse toDTO(Question question) {
        if (question == null) {
            return null;
        }

        return QuestionResponse.builder()
                .id(question.getId())
                .question(question.getQuestion())
                .answers(Arrays.asList(question.getAnswers()))
                .rightAnswer(question.getRightAnswer())
                .levels(Arrays.asList(question.getLevels()))
                .build();
    }

    public Question toEntity(QuestionDTO questionDTO) {
        if (questionDTO == null) {
            return null;
        }

        return Question.builder()
                .question(questionDTO.getQuestion())
                .answers((String[]) questionDTO.getAnswers().toArray())
                .rightAnswer(questionDTO.getRightAnswer())
                .levels((Integer[]) questionDTO.getLevels().toArray())
                .build();
    }

    public QuestionResponse toDTO(QuestionDTO questionDTO) {
        if (questionDTO == null) {
            return null;
        }

        return QuestionResponse.builder()
                .id(questionDTO.getId())
                .question(questionDTO.getQuestion())
                .answers(questionDTO.getAnswers())
                .rightAnswer(questionDTO.getRightAnswer())
                .levels(questionDTO.getLevels())
                .build();
    }
}