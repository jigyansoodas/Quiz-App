package com.quizapp.quiz_service.model;

import lombok.Data;

@Data
public class QuizCreation {
  private String quizName;
  private String quizDescription;
  private Integer quizId;
}
