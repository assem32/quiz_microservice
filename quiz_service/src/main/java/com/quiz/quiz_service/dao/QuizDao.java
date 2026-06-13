package com.quiz.quiz_service.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quiz.quiz_service.models.Quiz;


public interface QuizDao extends JpaRepository<Quiz,Integer>{
    
    
}
