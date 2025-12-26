package com.quizapp.quiz_service.controller;

import com.quizapp.quiz_service.model.QuestionWrapper;
import com.quizapp.quiz_service.model.Quiz;
import com.quizapp.quiz_service.model.QuizCreation;
import com.quizapp.quiz_service.model.QuizDto;
import com.quizapp.quiz_service.model.QuizResponse;
import com.quizapp.quiz_service.service.QuizService;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Slf4j
@RequestMapping("quiz")
public class QuizController {

  @Autowired QuizService quizService;

  @Autowired Environment environment;

  @GetMapping("{id}")
  public ResponseEntity<Quiz> getQuiz(@PathVariable Integer id) {
    log.info("Get Quiz with id {}", id);
    System.out.println(
        "Hitting quiz-service at port: " + environment.getProperty("local.server.port"));
    return quizService.findQuizById(id);
  }

  @PostMapping("create")
  public ResponseEntity<QuizCreation> createQuiz(@RequestBody QuizDto quizDto) {
    log.info("Got request to create a quiz");
    return quizService.createQuiz(quizDto);
  }

  @GetMapping("getQuestions/{id}")
  public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id) {
    log.info("Got request to get questions with id {}", id);
    return quizService.getQuizQuestions(id);
  }

  @PostMapping("submitAnswers/{id}")
  public ResponseEntity<Integer> submitAnswers(
      @PathVariable Integer id, @RequestBody List<QuizResponse> answers) {
    log.info("Got request to submit answers with id {}", id);
    return quizService.calculateResult(id, answers);
  }
}
