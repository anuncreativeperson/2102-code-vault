package com.example.demo.model.questions;

// Old/current-question state helper. It looks unused now, but leave it alone
// unless you're fixing the app and know for sure this is not needed.
public class CurrentQuestionTrueFalse {
    private static int currentTFquestion = 0;

    public static int getCurrentTFquestion() {
        return currentTFquestion;
    }

    public static void setCurrentTFquestion(int currentTFquestion) {
        CurrentQuestionTrueFalse.currentTFquestion = currentTFquestion;
    }
}