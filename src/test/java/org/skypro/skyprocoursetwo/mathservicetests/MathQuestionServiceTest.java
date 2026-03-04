package org.skypro.skyprocoursetwo.mathservicetests;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyprocoursetwo.model.Question;
import org.skypro.skyprocoursetwo.repository.QuestionRepository;
import org.skypro.skyprocoursetwo.services.impl.MathQuestionService;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MathQuestionServiceTest {

    @Mock
    private QuestionRepository repository;

    @InjectMocks
    private MathQuestionService service;

    @Test
    void addQuestion_ShouldReturnAddQuestion() {
        Question question = new Question("2+2", "4");

        when(repository.add(any(Question.class))).thenReturn(question);

        Question result = service.addQuestion("2+2", "4");

        assertEquals(question,result);
        verify(repository,times(1)).add(any(Question.class));
    }

    @Test
    void removeQuestion_ShouldReturnQuestionRemove() {
        Question question = new Question("4+4", "8");

        when(repository.remove(any(Question.class))).thenReturn(question);

        Question result = service.addQuestion("4+4", "8");

        assertEquals(question,result);
        verify(repository,times(1)).remove(any(Question.class));
    }

    @Test
    void getAllQuestions_ShouldReturnGetAll() {
        Set<Question> questions = Set.of(new Question("2+2", "4"), new Question("4+4", "8"));
        when(repository.getAll()).thenReturn(questions);

        Set<Question> result = service.getAllQuestions();
        assertEquals(2,result.size());
        verify(repository,times(1)).getAll();
    }

    @Test
    void getRandomQuestionById_ShouldReturnQuestion_WhenNotEmpty() {
        Question question = new Question("5+5", "10");

        when(repository.getAll()).thenReturn(Set.of(question));

        Question result = service.getRandomQuestion();

        assertEquals(question,result);
        verify(repository, atLeastOnce()).getAll();
    }

    @Test
    void getRandomQuestionById_ShouldReturnRandomQuestion_WhenEmpty() {
        Question question = new Question("10+5", "15");

        when(repository.getAll()).thenReturn(Set.of());

        assertThrows(RuntimeException.class, () -> service.getRandomQuestion());
    }

}
