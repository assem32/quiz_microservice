package com.quiz.quiz_service.models;

import lombok.Data;

@Data
public class QuizDto {
    private String title;
    private String category;
    private Integer numQ;
}
