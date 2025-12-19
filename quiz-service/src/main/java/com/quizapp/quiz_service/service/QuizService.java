package com.quizapp.quiz_service.service;

import com.netflix.discovery.converters.Auto;
import com.quizapp.quiz_service.model.QuestionWrapper;
import com.quizapp.quiz_service.model.Quiz;
import com.quizapp.quiz_service.model.QuizDto;
import com.quizapp.quiz_service.model.QuizResponse;
import com.quizapp.quiz_service.question_connection.IQuestionConnection;
import com.quizapp.quiz_service.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    @Autowired
    QuizRepository quizRepository;

    @Autowired
    IQuestionConnection questionConnection;

    public ResponseEntity<Quiz> findQuizById(int quizId) {
        return new ResponseEntity<>(quizRepository.findById(quizId), HttpStatusCode.valueOf(200));
    }

    public ResponseEntity<String> createQuiz(QuizDto quizDto) {
        String category = quizDto.getCategory();
        Integer numberOfQuestions = quizDto.getNumberOfQuestions();
        List<Integer> questionIds = questionConnection.getQuestionsForQuiz(category, numberOfQuestions).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(quizDto.getTitle());
        quiz.setQuestionIds(questionIds);
        quizRepository.save(quiz);
        return new ResponseEntity<>("Successfully created the quiz", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Quiz quiz = quizRepository.findById(id);
        List<Integer> questionIds = quiz.getQuestionIds();
        return questionConnection.getQuestionsFromId(questionIds);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<QuizResponse> answers) {
        return questionConnection.getScore(answers);
    }
}
