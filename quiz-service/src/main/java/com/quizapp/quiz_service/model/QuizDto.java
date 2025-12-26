package com.quizapp.quiz_service.model;

import lombok.Data;

@Data
public class QuizDto {
  String category;
  String title;
  Integer numberOfQuestions;
  String difficulty;
}
