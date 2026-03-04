package org.skypro.skyprocoursetwo.services.impl;


import org.skypro.skyprocoursetwo.exception.NoQuestion;
import org.skypro.skyprocoursetwo.model.Question;
import org.skypro.skyprocoursetwo.repository.QuestionRepository;
import org.skypro.skyprocoursetwo.services.QuestionService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Random;
import java.util.Set;

@Service("mathQuestionService")
public class MathQuestionService implements QuestionService {
    private final QuestionRepository repository;
    private final Random random = new Random();


    public MathQuestionService(@Qualifier("mathQuestionRepository") QuestionRepository repository) {
        this.repository = repository;
    }


    @Override
    public Question addQuestion(String q, String a) {
        return repository.add(new Question(q, a));
    }

    @Override
    public Question removeQuestion(String q, String a) {
        return repository.remove(new Question(q, a));
    }

    @Override
    public Set<Question> getAllQuestions() {
        return repository.getAll();
    }

    @Override
    public Question getRandomQuestion() {
        Set<Question> questions = repository.getAll();
        if (questions.isEmpty()) {
            throw new NoQuestion("There is no Math questions in the database.");
        }
        int index = random.nextInt(questions.size());
        return new ArrayList<>(questions).get(index);
    }
}
