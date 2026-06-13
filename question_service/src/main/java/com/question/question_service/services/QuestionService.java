package com.question.question_service.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.question.question_service.dao.QuestionDao;
import com.question.question_service.models.QuestionDto;
import com.question.question_service.models.Questions;
import com.question.question_service.models.Responses;



@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Questions>> getQuestions() {
        try{
            return new ResponseEntity<>(questionDao.findAll(),HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
        }
    }

    public List<Questions> getQuestionsCategory(String category) {
        return questionDao.findAllByCategory(category);
    }

    public String addQuestion(Questions question){
        questionDao.save(question);
        return "done";
    }

    public List<Integer> generateQuiz(String category, int numQ) {
        List<Integer> questionId = questionDao.findRandomQuestionsBuCategory(category, numQ);
        return questionId;
    }

    public ResponseEntity<List<QuestionDto>> getQuestionsById(List<Integer> ids) {
        List <Questions> questions = questionDao.findAll();

        List<QuestionDto> questionDtos = new ArrayList<>();

        for(Integer i : ids){
            for(Questions q : questions){
                if(i==q.getId())
            questionDtos.add(
                new QuestionDto(
                    q.getId(),
                    q.getQuestionTitle(),
                    q.getOptionOne(),
                    q.getOptionTwo(),
                    q.getOptionThree(),
                    q.getOptionFour()
                )
            );
        }
        }
        

        return new ResponseEntity<>(questionDtos,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Responses> responses) {
        
        int rightAnswer = 0;
        for (Responses response: responses){
            Optional<Questions> question = questionDao.findById(response.getId());
            if (response.getAnswer().equals(question.get().getRightAnswer())) {
                        rightAnswer++;
                    }
            
        }
        return new ResponseEntity<>(rightAnswer,HttpStatus.OK);
    }
    
}
