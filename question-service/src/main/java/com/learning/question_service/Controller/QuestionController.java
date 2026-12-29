package com.learning.question_service.Controller;


import com.learning.question_service.model.Question;
import com.learning.question_service.model.QuestionWrapper;
import com.learning.question_service.model.Response;
import com.learning.question_service.services.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {
    @Autowired
    QuestionService questionService;

    @GetMapping("/allQuestions")
    public List<Question> getAllQuestions(){
        return questionService.getAllQuestions().getBody();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addQuestion(
            @RequestBody Question question) {

        return ResponseEntity.ok(
                questionService.addQuestion(question)
        );
    }

    @GetMapping("/category/{category}")
    public List<Question> getQuestionByCategory(@PathVariable String category){
        return questionService.getQuestionByCategory(category).getBody();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateQuestion(@PathVariable int id, @RequestBody Question question) {

        return ResponseEntity.ok(
                questionService.updateQuestion(id, question)
        );
    }

    @DeleteMapping("/delete/{id}")
    public Void deleteQuestion(@PathVariable int id){
        return questionService.deleteQuestion(id);
    }


    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(
            @RequestParam String category, @RequestParam Integer numOfQuestions){
        return questionService.getQuestionsForQuiz(category,numOfQuestions);
    }

    @PostMapping("/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds){
        return questionService.getQuestionsFromId(questionIds);
    }


    @PostMapping("/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        return questionService.getScore(responses);
    }
}
