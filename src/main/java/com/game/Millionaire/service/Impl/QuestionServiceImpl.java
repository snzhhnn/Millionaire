package com.game.Millionaire.service.Impl;

import com.game.Millionaire.dto.request.QuestionDTO;
import com.game.Millionaire.dto.response.QuestionResponse;
import com.game.Millionaire.mapper.QuestionMapper;
import com.game.Millionaire.model.Question;
import com.game.Millionaire.repository.QuestionRepository;
import com.game.Millionaire.service.QuestionService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final QuestionMapper questionMapper;


    @Override
    public QuestionResponse createQuestion(@NotNull QuestionDTO questionDTO) {
        Question question = questionMapper.toEntity(questionDTO);
        return questionMapper.toDTO(questionRepository.save(question));
    }

    @Override
    public QuestionResponse updateQuestion(@NotNull QuestionDTO questionDTO) {
        Question question = questionMapper.toEntity(questionDTO);
        return questionMapper.toDTO(questionRepository.save(question));
    }

    @Override
    public void deleteQuestion(@NotNull UUID id) {
        questionRepository.deleteById(id);
    }

    @Override
    public QuestionResponse changeQuestion(Integer level, List<QuestionDTO> questions) {
        UUID[] questionIds = questions.stream()
                .map(QuestionDTO::getId)
                .toArray(UUID[]::new);
        return questionMapper.toDTO(questionRepository.changeQuestionByLevel(level, questionIds));
    }

    @Override
    public List<QuestionResponse> getQuestionsForGame() {
        List<Question> questions = questionRepository.getQuestionsForGame();
        return questions.stream()
                .map(questionMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionResponse> getQuestionsByLevel(Integer level) {
        List<Question> questions = questionRepository.getAllByLevel(level);

        return questions.stream()
                .map(questionMapper::toDTO)
                .collect(Collectors.toList());
    }
}
