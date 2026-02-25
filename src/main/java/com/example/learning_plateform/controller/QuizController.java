package com.example.learning_plateform.controller;

import com.example.learning_plateform.dto.QuizSubmissionRequest;
import com.example.learning_plateform.entity.Quiz;
import com.example.learning_plateform.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    // Instructor create quiz
    @PostMapping("/instructor/quiz")
    public Quiz createQuiz(@RequestBody Quiz quiz) {
        return quizService.createQuiz(quiz);
    }

    // Student submit quiz
    @PostMapping("/student/submit-quiz")
    public int submitQuiz(@RequestBody QuizSubmissionRequest request) {
        return quizService.submitQuiz(request);
    }

    @GetMapping("/student/results")
    public List<?> getMyResults() {
        return quizService.getStudentResults();
    }
}