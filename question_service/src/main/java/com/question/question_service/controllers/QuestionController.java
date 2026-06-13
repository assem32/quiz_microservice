package com.question.question_service.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.question.question_service.models.QuestionDto;
import com.question.question_service.models.Questions;
import com.question.question_service.models.Responses;
import com.question.question_service.services.QuestionService;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("questions")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestion")
    public ResponseEntity<List<Questions>> getQuestions() {
        return questionService.getQuestions();
    }

    @GetMapping("/category/{category}")
    public List<Questions> getMethodName(@PathVariable String category) {
        return questionService.getQuestionsCategory(category);
    }

    @PostMapping("/add")
    public String addQuesiton(@RequestBody Questions question) {        
        return questionService.addQuestion(question);
    }

    @GetMapping("generateQuiz")
    public List<Integer> generateQuiz(@RequestParam String category,@RequestParam int numQ) {
        return questionService.generateQuiz(category,numQ);
    }

    @PostMapping("getQuestion")
    public ResponseEntity<List<QuestionDto>> getQuestions(@RequestBody List<Integer> ids) {
        return questionService.getQuestionsById(ids);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Responses> responses) {
        return questionService.getScore(responses);
    }
}
