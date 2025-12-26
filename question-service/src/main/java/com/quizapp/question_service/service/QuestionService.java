package com.quizapp.question_service.service;

import com.quizapp.question_service.model.Question;
import com.quizapp.question_service.model.QuestionWrapper;
import com.quizapp.question_service.model.QuizResponse;
import com.quizapp.question_service.repository.QuestionRepository;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class QuestionService {

  @Autowired QuestionRepository questionRepository;

  public ResponseEntity<List<Question>> getAllQuestions() {
    log.info("Getting all questions");
    return new ResponseEntity<>(questionRepository.findAll(), HttpStatus.OK);
  }

  public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
    log.info("Getting questions by category {}", category);
    return new ResponseEntity<>(questionRepository.findByCategory(category), HttpStatus.OK);
  }

  public ResponseEntity<List<Question>> getQuestionsByDifficulty(String difficulty) {
    log.info("Getting questions by difficulty {}", difficulty);
    return new ResponseEntity<>(questionRepository.findByDifficulty(difficulty), HttpStatus.OK);
  }

  public ResponseEntity<String> addQuestion(Question question) {
    log.info("Adding question to the repository {}", question);
    questionRepository.save(question);
    return new ResponseEntity<>("Question added successfully", HttpStatus.OK);
  }

  public ResponseEntity<List<Integer>> getQuestionsForQuiz(
      String category, String difficulty, Integer numberOfQuestions) {
    log.info(
        "Getting questions for quiz with category {} difficulty {} and number of questions {}",
        category,
        difficulty,
        numberOfQuestions);
    List<Integer> questions =
        questionRepository.findRandomQuestionsForQuiz(category, difficulty, numberOfQuestions);
    if (questions.isEmpty()) {
      log.error("Could not find the required number of questions for the quiz");
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    return new ResponseEntity<>(questions, HttpStatus.OK);
  }

  public ResponseEntity<List<QuestionWrapper>> getQuestionsFromIds(List<Integer> ids) {
    log.info("Getting questions from ids {}", ids);
    List<QuestionWrapper> questionWrappers = new ArrayList<>();
    List<Question> questions = new ArrayList<>();
    for (Integer id : ids) {
      Question q = questionRepository.findById(id).get();
      QuestionWrapper questionWrapper = new QuestionWrapper();
      questionWrapper.setId(id);
      questionWrapper.setQuestionTitle(q.getQuestionTitle());
      questionWrapper.setOption1(q.getOption1());
      questionWrapper.setOption2(q.getOption2());
      questionWrapper.setOption3(q.getOption3());
      questionWrapper.setOption4(q.getOption4());
      questionWrappers.add(questionWrapper);
    }
    return new ResponseEntity<>(questionWrappers, HttpStatus.OK);
  }

  public ResponseEntity<Integer> getScore(List<QuizResponse> answers) {
    log.info("Getting score for answers");
    int score = 0;
    for (QuizResponse answer : answers) {
      Question question = questionRepository.findById(answer.getId()).get();
      if (question.getCorrectOption() == answer.getChosenOption()) {
        score++;
      }
    }
    log.info("Score {}", score);
    return new ResponseEntity<>(score, HttpStatus.OK);
  }

  public ResponseEntity<String> addQuestions(List<Question> questions) {
    log.info("Adding multiple questions to the repository");
    questionRepository.saveAll(questions);
    return new ResponseEntity<>("All Questions added successfully", HttpStatus.OK);
  }
}
