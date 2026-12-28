package com.learning.quizzApp.Controller;

import com.learning.quizzApp.model.Question;
import com.learning.quizzApp.services.QuestionService;
import jakarta.validation.Valid;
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
            @Valid @RequestBody Question question) {

        return ResponseEntity.ok(
                questionService.addQuestion(question)
        );
    }

    @GetMapping("/category/{category}")
    public List<Question> getQuestionByCategory(@PathVariable String category){
        return questionService.getQuestionByCategory(category).getBody();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateQuestion(@PathVariable int id, @Valid @RequestBody Question question) {

        return ResponseEntity.ok(
                questionService.updateQuestion(id, question)
        );
    }

    @DeleteMapping("/delete/{id}")
    public Void deleteQuestion(@PathVariable int id){
        return questionService.deleteQuestion(id);
    }
}
