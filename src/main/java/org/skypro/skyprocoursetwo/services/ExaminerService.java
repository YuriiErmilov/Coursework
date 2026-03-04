package org.skypro.skyprocoursetwo.services;


import org.skypro.skyprocoursetwo.model.Question;

import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestions(int amount);
}
