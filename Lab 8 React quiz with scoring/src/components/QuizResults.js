// The boring last page. The Quiz has already done the math and just hands this
// component a score. It looks up a sleepy little message for that score.
import React from 'react';

const resultMessages = {
    0: 'The Miles Morales method still gets you a zero yknow',
    1: 'Did you crack open a single book?',
    2: 'A little more studying next time',
    3: 'Hey! Not bad :D',
    4: 'You did your best...and were the best!!'
};

function QuizResults({ score, total }) {
    return (
        <main className="quiz-results">
            <div className="quiz-results-content">
                <h1>Quiz Results</h1>
                <p>Your score: {score} / {total}</p>
                <p>{resultMessages[score]}</p>
            </div>
        </main>
    );
}

export default QuizResults;
