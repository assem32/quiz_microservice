package com.quiz.quiz_service.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.quiz.quiz_service.dao.QuizDao;
import com.quiz.quiz_service.feign.QuizInterface;
import com.quiz.quiz_service.models.QuestionDto;
import com.quiz.quiz_service.models.Quiz;
import com.quiz.quiz_service.models.Responses;


@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuizInterface quizInterface;
    public String createQuiz(String category,int numQ,String title){
        List<Integer> questions = quizInterface.generateQuiz(category, numQ);

        System.out.println(">>> THE QUESTION-SERVICE RETURNED THESE IDs: " + questions);
        
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionsId(questions);
        quizDao.save(quiz);
        return "hey";
    }

    public ResponseEntity<List<QuestionDto>> getQuiz(int id) {
        Optional<Quiz> quiz = quizDao.findById(id);
        List<Integer> quiIds= quiz.get().getQuestionsId();
        
        List<QuestionDto> questionUser = new ArrayList<>();

        questionUser = quizInterface.getQuestions(quiIds).getBody();

     
        return new ResponseEntity<>(questionUser,HttpStatus.OK);
    }

    public ResponseEntity<Integer> submit(int id, List<Responses> responses) {
        int score = quizInterface.getScore(responses).getBody();
        return new ResponseEntity<>(score,HttpStatus.OK);
    }
}
