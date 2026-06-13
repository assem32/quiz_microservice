package com.quiz.quiz_service.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.quiz.quiz_service.models.QuestionDto;
import com.quiz.quiz_service.models.Responses;

@FeignClient("QUESTION-SERVICE")
public interface QuizInterface {

    @GetMapping("/questions/generateQuiz")
    public List<Integer> generateQuiz(@RequestParam String category,@RequestParam int numQ);

    @PostMapping("/questions/getQuestion")
    public ResponseEntity<List<QuestionDto>> getQuestions(@RequestBody List<Integer> ids);

    @PostMapping("/questions/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Responses> responses);
    
}
