package com.game.Millionaire.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@Builder
public class QuestionResponse {
    private UUID id;
    private String question;
    private List<String> answers;
    private Integer rightAnswer;
    private List<Integer> levels;
}