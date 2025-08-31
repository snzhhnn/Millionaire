package com.game.Millionaire.service.Impl;

import com.game.Millionaire.dto.request.QuestionDTO;
import com.game.Millionaire.dto.response.QuestionResponse;
import com.game.Millionaire.mapper.QuestionMapper;
import com.game.Millionaire.service.HintService;
import com.game.Millionaire.service.QuestionService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;


@Service
@RequiredArgsConstructor
public class HintServiceImpl implements HintService {

    private final QuestionService questionService;
    private final QuestionMapper questionMapper;

    @Override
    public QuestionResponse removeTwoIncorrectAnswers(@NotNull QuestionDTO questionDTO) {
        List<String> answers = new ArrayList<>();
        int index = indexOfRandomAnswer(questionDTO);
        answers.add(questionDTO.getAnswers().get(questionDTO.getRightAnswer()));
        answers.add(questionDTO.getAnswers().get(index));
        questionDTO.setAnswers(answers);
        return questionMapper.toDTO(questionDTO);
    }

    @Override
    public QuestionResponse changeQuestion(@NotNull Integer level, List<QuestionDTO> questions) {
        return questionService.changeQuestion(level, questions);
    }

    @Override
    public Map<String, Integer> helpFromTheAudience(@NotNull QuestionDTO questionDTO) {
        int rightAnswer = (int) (50 + Math.random() * 35);
        int firstAnswer = (int) (Math.random() * (100-rightAnswer));
        int secondAnswer = (int) (Math.random() * (100-rightAnswer-firstAnswer));
        int thirdAnswer = 100-rightAnswer - firstAnswer - secondAnswer;
        Map<String, Integer> answers = new HashMap<>();

        List<String> answersArray = new ArrayList<>(questionDTO.getAnswers());
        answers.put(questionDTO.getAnswers().get(questionDTO.getRightAnswer()), rightAnswer);

        answersArray.remove((int) questionDTO.getRightAnswer());

        answers.put(answersArray.getFirst(), firstAnswer);
        answers.put(answersArray.get(1), secondAnswer);
        answers.put(answersArray.getLast(), thirdAnswer);

        return answers;
    }

    private int indexOfRandomAnswer(QuestionDTO questionDTO) {
        int index = (int) (Math.random() * 4);
        if (index != questionDTO.getRightAnswer()) {
            return index;
        } else {
            indexOfRandomAnswer(questionDTO);
            return 0;
        }
    }
}
