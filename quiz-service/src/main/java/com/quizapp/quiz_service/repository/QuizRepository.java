package com.quizapp.quiz_service.repository;

import com.quizapp.quiz_service.model.Quiz;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizRepository {

    Quiz findById(int id);
    List<Quiz> findAll();
    Quiz save(Quiz quiz);
    Quiz update(Quiz quiz);
}
