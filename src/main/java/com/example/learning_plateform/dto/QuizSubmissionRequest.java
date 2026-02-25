package com.example.learning_plateform.dto;

import lombok.Data;

import java.util.Map;

@Data
public class QuizSubmissionRequest {

    private Long quizId;

    // Key = QuestionId
    // Value = Selected Answer (A/B/C/D)
    private Map<Long, String> answers;
}