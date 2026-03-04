package org.skypro.skyprocoursetwo.services.impl;

import org.skypro.skyprocoursetwo.model.Question;
import org.skypro.skyprocoursetwo.services.ExaminerService;
import org.skypro.skyprocoursetwo.services.QuestionService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final List<QuestionService> services;
    private final Random random = new Random();

    public ExaminerServiceImpl(@Qualifier("javaQuestionService") QuestionService javaService,@Qualifier("mathQuestionService") QuestionService mathService){
        this.services = List.of(javaService,mathService);
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        Set<Question> allQuestions = new HashSet<>();
        for(QuestionService service : services){
            allQuestions.addAll(service.getAllQuestions());
        }
        if(amount > allQuestions.size()){
            throw  new IllegalArgumentException("More than amount of questions");
        }

        Set<Question> result = new HashSet<>();
        List<Question> list = new ArrayList<>(allQuestions);
        while(result.size() < amount){
            result.add(list.get(random.nextInt(list.size())));
        }
        return result;
    }
}
