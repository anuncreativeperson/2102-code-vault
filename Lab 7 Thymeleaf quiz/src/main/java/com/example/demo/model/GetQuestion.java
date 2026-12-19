package com.example.demo.model;

import com.example.demo.model.questions.*;

/**
 * Model-layer facade for retrieving a quiz question.
 * The controller uses this class instead of accessing the question collection directly.
 */
public class GetQuestion {
    private static ArrayQuestionsTrueFalse arrayListQuestionsTF = new ArrayQuestionsTrueFalse();

    public GetQuestion() { }

    public com.example.demo.model.questions.QuestionTrueFalse nextQuestion(int count) {
        return arrayListQuestionsTF.nextQuestion(count);
    }

}