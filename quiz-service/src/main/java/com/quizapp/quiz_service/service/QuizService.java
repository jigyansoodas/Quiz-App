package com.quizapp.quiz_service.service;

import com.quizapp.quiz_service.connection.IQuestionConnection;
import com.quizapp.quiz_service.model.QuestionWrapper;
import com.quizapp.quiz_service.model.Quiz;
import com.quizapp.quiz_service.model.QuizCreation;
import com.quizapp.quiz_service.model.QuizDto;
import com.quizapp.quiz_service.model.QuizResponse;
import com.quizapp.quiz_service.repository.QuizRepository;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class QuizService {

  @Autowired QuizRepository quizRepository;

  @Autowired IQuestionConnection questionConnection;

  public ResponseEntity<Quiz> findQuizById(int quizId) {
    log.info("Finding Quiz by id: " + quizId);
    return new ResponseEntity<>(quizRepository.findById(quizId).get(), HttpStatusCode.valueOf(200));
  }

  public ResponseEntity<QuizCreation> createQuiz(QuizDto quizDto) {
    String category = quizDto.getCategory();
    Integer numberOfQuestions = quizDto.getNumberOfQuestions();
    String difficulty = quizDto.getDifficulty();
    if (difficulty == null) {
      difficulty = "Easy";
    }
    if (category == null) {
      category = "General";
    }
    if (numberOfQuestions == null) {
      numberOfQuestions = 5;
    }
    log.info(
        "Creating Quiz with provided details: category: {} difficulty: {} number of questions: {}",
        category,
        difficulty,
        numberOfQuestions);
    List<Integer> questionIds;
    try {
      questionIds =
          questionConnection.getQuestionsForQuiz(category, difficulty, numberOfQuestions).getBody();
    } catch (Exception e) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    Quiz quiz = new Quiz();
    quiz.setTitle(quizDto.getTitle());
    quiz.setQuestionIds(questionIds);
    quizRepository.save(quiz);
    QuizCreation quizCreated = new QuizCreation();
    quizCreated.setQuizId(quiz.getId());
    quizCreated.setQuizName(quizDto.getTitle());
    return new ResponseEntity<>(quizCreated, HttpStatus.CREATED);
  }

  public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
    log.info("Getting Quiz Questions for: " + id);
    Quiz quiz = quizRepository.findById(id).get();
    List<Integer> questionIds = quiz.getQuestionIds();
    return questionConnection.getQuestionsFromId(questionIds);
  }

  public ResponseEntity<Integer> calculateResult(Integer id, List<QuizResponse> answers) {
    log.info("Calling question service to get results for: " + id);
    return questionConnection.getScore(answers);
  }
}
