package com.game.Millionaire.controller;

import com.game.Millionaire.dto.request.QuestionDTO;
import com.game.Millionaire.dto.response.QuestionResponse;
import com.game.Millionaire.service.HintService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/hints")
@RequiredArgsConstructor
public class HintController {

    private final HintService hintService;

    @PostMapping("/two-correct-answers")
    public ResponseEntity<QuestionResponse> removeTwoIncorrectAnswers(@RequestBody QuestionDTO questionDTO) {
        QuestionResponse questionWithNewAnswers = hintService.removeTwoIncorrectAnswers(questionDTO);
        return ResponseEntity.ok(questionWithNewAnswers);
    }

    @PostMapping("/new-question")
    public ResponseEntity<QuestionResponse> changeQuestion(@RequestParam Integer level, @RequestBody List<QuestionDTO> questions) {
        QuestionResponse newQuestion = hintService.changeQuestion(level, questions);
        return ResponseEntity.ok(newQuestion);
    }

    @PostMapping("/help-from-audience")
    public ResponseEntity<Map<String, Integer>> helpFromTheAudience(@RequestBody QuestionDTO questionDTO) {
        Map<String, Integer> answersWithPercents = hintService.helpFromTheAudience(questionDTO);
        return ResponseEntity.ok(answersWithPercents);
    }
}
