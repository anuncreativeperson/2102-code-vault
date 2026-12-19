package com.example.demo.model.questions;

/**
 * One true-or-false question. Holds the words people read and the correct
 * answer. One question, one answer, no 3am overthinking required.
 */
public class QuestionTrueFalse {
    private String question;
    private Boolean answer;

    public QuestionTrueFalse(String question, Boolean answer) {
        this.question = question;
        this.answer = answer;
    }

    public void setQuestion(String q) {
        question = q;
    }

    public String getQuestion() {
        return question;
    }
    public void setAnswer(Boolean a) {
        answer = a;
    }
    public Boolean getAnswer() {
        return answer;
    }

};