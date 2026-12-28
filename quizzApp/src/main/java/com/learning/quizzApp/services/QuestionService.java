package com.learning.quizzApp.services;

import com.learning.quizzApp.Dao.QuestionDao;
import com.learning.quizzApp.Exception.BadRequest;
import com.learning.quizzApp.Exception.QuestionNotFoundException;
import com.learning.quizzApp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {
    @Autowired
    QuestionDao dao;

    //get All Questions
    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(dao.findAll(), HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    //Create Question
    public ResponseEntity<String> addQuestion(Question question) {
        dao.save(question);
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    //find questions by category
    public  ResponseEntity<List<Question>> getQuestionByCategory(String category) {
        try {
            return new ResponseEntity<>(dao.findByCategory(category),HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    //update question
    public String updateQuestion(int id,Question question) {
        Question existingQuestion = dao.findById(id)
                .orElseThrow(() ->
                        new QuestionNotFoundException("\"Question not found with ID: \" + id")
                );

        existingQuestion.setQuestionTitle(question.getQuestionTitle());
        existingQuestion.setOption1(question.getOption1());
        existingQuestion.setOption2(question.getOption2());
        existingQuestion.setOption3(question.getOption3());
        existingQuestion.setOption4(question.getOption4());
        existingQuestion.setRightAnswer(question.getRightAnswer());
        existingQuestion.setDifficultyLevel(question.getDifficultyLevel());
        existingQuestion.setCategory(question.getCategory());

        dao.save(existingQuestion);

        return "Updated successfully!!";
    }

    public Void deleteQuestion(int id) {
        dao.deleteById(id);
        return null;
    }
}
