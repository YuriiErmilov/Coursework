package org.skypro.skyprocoursetwo.repository.impl;

import org.skypro.skyprocoursetwo.model.Question;
import org.skypro.skyprocoursetwo.repository.QuestionRepository;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Repository("javaQuestionRepository")
public class MemoryQuestionRepository  implements QuestionRepository {
    private final Set<Question> questions = new HashSet<>();

    @Override
    public Question add(Question question) {
        questions.add(question);
        return question;
    }

    @Override
    public Question remove(Question question) {
        questions.remove(question);
        return question;
    }

    @Override
    public Set<Question> getAll() {
        return Collections.unmodifiableSet(questions);
    }

@Repository("mathQuestionRepository")
class MemoryMathQuestionRepository implements QuestionRepository {
        private final Set<Question> questions = new HashSet<>();

        @Override
        public Question add(Question question) {
            questions.add(question);
            return question;
        }

        @Override
        public Question remove(Question question) {
            questions.remove(question);
            return question;
        }

        @Override
        public Set<Question> getAll() {
            return Collections.unmodifiableSet(questions);
        }
}


}
