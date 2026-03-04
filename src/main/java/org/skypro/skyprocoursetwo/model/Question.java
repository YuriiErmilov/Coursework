package org.skypro.skyprocoursetwo.model;


import java.util.Objects;

public class Question {
    private final String question;
    private final String answer;

    public Question(String question, String answer) {
        if(question == null || question.isEmpty() || answer == null || answer.isEmpty()){
            throw new IllegalArgumentException("Question or answer cannot be null or empty");
        }
        this.question = question;
        this.answer = answer;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if(!(obj instanceof Question))
            return false;
        Question that = (Question)obj;

        return question.equals(that.question) && answer.equals(that.answer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, answer);
    }
}
