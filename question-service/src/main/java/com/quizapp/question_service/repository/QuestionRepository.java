package com.quizapp.question_service.repository;

import com.quizapp.question_service.model.Question;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {
  @Query(
      value = "SELECT * FROM Question q WHERE LOWER(q.category)=LOWER(:category)",
      nativeQuery = true)
  List<Question> findByCategory(String category);

  @Query(
      value = "SELECT * FROM Question q WHERE LOWER(q.difficulty)=LOWER(:difficulty)",
      nativeQuery = true)
  List<Question> findByDifficulty(String difficulty);

  @Query(
      value =
          "SELECT q.id FROM Question q WHERE LOWER(q.category)=LOWER(:category) AND LOWER(q.difficulty)=LOWER(:difficulty) ORDER BY RANDOM() LIMIT :numberOfQuestions",
      nativeQuery = true)
  List<Integer> findRandomQuestionsForQuiz(
      String category, String difficulty, int numberOfQuestions);
}
