package com.quizapp.question_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistration;

@SpringBootApplication
@FilterRegistration
public class QuestionServiceApplication {

  public static void main(String[] args) {
    SpringApplication.run(QuestionServiceApplication.class, args);
  }
}
