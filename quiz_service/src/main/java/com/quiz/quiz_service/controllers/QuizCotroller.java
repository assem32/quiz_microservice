package com.quiz.quiz_service.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.quiz.quiz_service.models.QuestionDto;
import com.quiz.quiz_service.models.QuizDto;
import com.quiz.quiz_service.models.Responses;
import com.quiz.quiz_service.services.QuizService;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("quiz")
public class QuizCotroller {

    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public String createQuiz(@RequestBody QuizDto quizDto) {
        return quizService.createQuiz(quizDto.getCategory(),quizDto.getNumQ(),quizDto.getTitle());
    }

    @GetMapping("/getQuiz/{id}")
    public ResponseEntity<List<QuestionDto>> getQuiz(@PathVariable int id){
        return quizService.getQuiz(id);
    }

    @PostMapping("/answer/{id}")
    public ResponseEntity<Integer> submit(@PathVariable int id,@RequestBody List<Responses> responses) {
        return quizService.submit(id,responses);
    }
    
    
    
}
