package com.learning.quizzApp.services;

import com.learning.quizzApp.Dao.QuestionDao;
import com.learning.quizzApp.Dao.QuizDao;
import com.learning.quizzApp.model.Question;
import com.learning.quizzApp.model.QuestionWrapper;
import com.learning.quizzApp.model.Quiz;
import com.learning.quizzApp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuestionDao questionDao;


    public ResponseEntity<String> createQuiz(String category, int noOfQuestions, String title) {
        List<Question> questions = questionDao.getRandomQuestionsByCategory(category,noOfQuestions);
        Quiz quiz = new Quiz();

        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>("Success", HttpStatus.CREATED);


    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Question> questionsFromDB = quiz.get().getQuestions();
        List<QuestionWrapper> questionsForUser = new ArrayList<>();

        for(Question q : questionsFromDB){
            QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestionTitle(),
                    q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
            questionsForUser.add(qw);
        }
        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        Quiz quiz = quizDao.findById(id).get();
        List<Question> questions = quiz.getQuestions();
        int correctAns = 0;
        for (int i = 0; i < questions.size(); i++) {

            if (questions.get(i).getRightAnswer()
                    .equalsIgnoreCase(responses.get(i).getResponse())) {

                correctAns++;
            }
        }

        return new ResponseEntity<>(correctAns, HttpStatus.OK);
    }
}
