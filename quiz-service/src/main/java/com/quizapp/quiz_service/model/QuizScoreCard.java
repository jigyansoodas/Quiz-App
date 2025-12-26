package com.quizapp.quiz_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class QuizScoreCard {
  @Id private Integer id;

  private String userId;
  private String quizId;
  private Integer bestScore;
}
