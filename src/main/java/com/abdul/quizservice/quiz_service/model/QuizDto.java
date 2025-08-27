package com.abdul.quizservice.quiz_service.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class QuizDto {
    String categoryName;
    Integer numQuestions;
    String title;
}
