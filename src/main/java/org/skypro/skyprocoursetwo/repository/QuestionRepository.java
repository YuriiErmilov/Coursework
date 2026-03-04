package org.skypro.skyprocoursetwo.repository;

import org.skypro.skyprocoursetwo.model.Question;

import java.util.Set;

public interface QuestionRepository {
    Question add(Question question);
    Question remove(Question question);
    Set<Question> getAll();
}
