package com.learning.quiz_service.services;

import com.learning.quiz_service.Dao.QuizDao;
import com.learning.quiz_service.feign.QuizInterface;
import com.learning.quiz_service.model.QuestionWrapper;
import com.learning.quiz_service.model.Quiz;
import com.learning.quiz_service.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuizInterface quizInterface;


    public ResponseEntity<String> createQuiz(String category, int noOfQuestions, String title) {
       List<Integer> questions = quizInterface.getQuestionsForQuiz(category,noOfQuestions).getBody();
       Quiz quiz = new Quiz();
       quiz.setQuestionIds(questions);
       quiz.setTitle(title);
       quizDao.save(quiz);
       return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {

        Quiz quiz = quizDao.findById(id).get();
        List<Integer> questionIds = quiz.getQuestionIds();
        ResponseEntity<List<QuestionWrapper>> questions =quizInterface.getQuestionsFromId(questionIds);
        return questions;
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        ResponseEntity<Integer> score = quizInterface.getScore(responses);
        return score;
    }
}
