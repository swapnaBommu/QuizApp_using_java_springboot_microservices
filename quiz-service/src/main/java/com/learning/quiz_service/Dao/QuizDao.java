package com.learning.quiz_service.Dao;

import com.learning.quiz_service.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;


public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
