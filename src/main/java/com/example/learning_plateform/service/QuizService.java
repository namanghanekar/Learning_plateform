package com.example.learning_plateform.service;

import com.example.learning_plateform.dto.QuizSubmissionRequest;
import com.example.learning_plateform.entity.*;
import com.example.learning_plateform.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final ResultRepository resultRepository;
    private final UserRepository userRepository;

    public Quiz createQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public int submitQuiz(QuizSubmissionRequest request) {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User student = userRepository.findByEmail(email).orElseThrow();

        List<Question> questions = questionRepository.findByQuizId(request.getQuizId());

        int score = 0;
        Map<Long, String> answers = request.getAnswers();

        for (Question q : questions) {
            if (answers.get(q.getId()).equals(q.getCorrectAnswer())) {
                score++;
            }
        }

        Result result = new Result();
        result.setQuiz(quizRepository.findById(request.getQuizId()).orElseThrow());
        result.setStudent(student);
        result.setScore(score);

        resultRepository.save(result);

        student.setPoints(student.getPoints() + score * 10);
        userRepository.save(student);

        return score;
    }

    public List<Result> getStudentResults() {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User student = userRepository.findByEmail(email).orElseThrow();

        return resultRepository.findByStudentId(student.getId());
    }
}