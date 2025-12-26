package com.quizapp.quiz_service.connection;

import com.quizapp.quiz_service.model.QuestionWrapper;
import com.quizapp.quiz_service.model.QuizResponse;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("QUESTION-SERVICE")
public interface IQuestionConnection {

  @GetMapping("question/getQuestionsForQuiz")
  public ResponseEntity<List<Integer>> getQuestionsForQuiz(
      @RequestParam String category,
      @RequestParam String difficulty,
      @RequestParam Integer numberOfQuestions);

  @PostMapping("question/getQuestionsFromIds")
  public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(
      @RequestBody List<Integer> questionIds);

  @PostMapping("question/getScore")
  public ResponseEntity<Integer> getScore(@RequestBody List<QuizResponse> quizResponses);
}
