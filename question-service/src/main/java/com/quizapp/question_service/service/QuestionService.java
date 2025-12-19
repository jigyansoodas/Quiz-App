package com.quizapp.question_service.service;

import com.quizapp.question_service.model.Question;
import com.quizapp.question_service.model.QuestionWrapper;
import com.quizapp.question_service.model.QuizResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    public ResponseEntity<List<Question>> getAllQuestions() {
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
    }

    public ResponseEntity<String> addQuestion(Question question) {
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, Integer numberOfQuestions) {
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromIds(List<Integer> ids) {
    }

    public ResponseEntity<Integer> getScore(List<QuizResponse> answers) {
    }
}
