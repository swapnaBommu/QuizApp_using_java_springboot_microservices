package com.learning.quizzApp.Dao;

import com.learning.quizzApp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {

    List<Question> findByCategory(String category);

    @Query(value = "SELECT * FROM question q WHERE q.category = :category ORDER BY RANDOM() LIMIT :noOfQuestions",
            nativeQuery = true)
    List<Question> getRandomQuestionsByCategory(
            @Param("category") String category,
            @Param("noOfQuestions") int noOfQuestions
    );
}
