package com.game.Millionaire.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "question")
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    @Size(max = 256)
    @Column(name = "question", nullable = false)
    private String question;
    @Column(name = "answers", nullable = false)
    private String[] answers;
    @Column(name = "right_answer", nullable = false)
    @Min(value = 1, message = "Right answer must be at least 1")
    @Max(value = 4, message = "Right answer must be at most 4")
    private Integer rightAnswer;
    @Size(min = 1, max = 15)
    @Column(name = "levels", nullable = false)
    private Integer[] levels;
}