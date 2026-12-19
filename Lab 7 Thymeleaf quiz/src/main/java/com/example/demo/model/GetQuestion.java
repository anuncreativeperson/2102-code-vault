package com.example.demo.model;

import com.example.demo.model.questions.*;

/**
 * The lazy shortcut to a question. Controller asks this, this asks the question
 * list, nobody has to know the messy parts. Thank you, abstraction.
 */
public class GetQuestion {
    private static ArrayQuestionsTrueFalse arrayListQuestionsTF = new ArrayQuestionsTrueFalse();

    public GetQuestion() { }

    public com.example.demo.model.questions.QuestionTrueFalse nextQuestion(int count) {
        return arrayListQuestionsTF.nextQuestion(count);
    }

}