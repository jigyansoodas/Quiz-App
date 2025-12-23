package com.quizapp.question_service.controller;

import com.quizapp.question_service.model.Question;
import com.quizapp.question_service.model.QuestionWrapper;
import com.quizapp.question_service.model.QuizResponse;
import com.quizapp.question_service.service.QuestionService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("question")
public class QuestionController {

  @Autowired QuestionService questionService;

  @Autowired Environment environment;

  @GetMapping("allQuestions")
  public ResponseEntity<List<Question>> getAllQuestions() {
    return questionService.getAllQuestions();
  }

  @GetMapping("category/{category}")
  public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
    return questionService.getQuestionsByCategory(category);
  }

  @PostMapping("add")
  public ResponseEntity<String> addQuestion(@RequestBody Question question) {
    return questionService.addQuestion(question);
  }

  @PostMapping("addQuestions")
  public ResponseEntity<String> addQuestions(@RequestBody List<Question> questions) {
    return questionService.addQuestions(questions);
  }

  @GetMapping("getQuestionsForQuiz")
  public ResponseEntity<List<Integer>> getQuestionsForQuiz(
      @RequestParam String category, @RequestParam Integer numberOfQuestions) {
    return questionService.getQuestionsForQuiz(category, numberOfQuestions);
  }

  @PostMapping("getQuestionsFromIds")
  public ResponseEntity<List<QuestionWrapper>> getQuestionsFromIds(@RequestBody List<Integer> ids) {
    System.out.println(
        "Hitting question-service on port: " + environment.getProperty("local.server.port"));
    return questionService.getQuestionsFromIds(ids);
  }

  @PostMapping("getScore")
  public ResponseEntity<Integer> getScore(@RequestBody List<QuizResponse> answers) {
    return questionService.getScore(answers);
  }
}
