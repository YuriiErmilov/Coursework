package org.skypro.skyprocoursetwo.services;

import org.skypro.skyprocoursetwo.model.Question;

import java.util.Set;

public interface QuestionService {

    Question addQuestion(String question, String answer);
    Question removeQuestion(String question, String answer);
    Set<Question> getAllQuestions ();
    Question getRandomQuestion();
}
