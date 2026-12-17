const calculateScore = (questions, answers) => ({
    score: questions.reduce(
        (totalScore, question) => totalScore + (answers[question.id] === true ? 1 : 0),
        0
    ),
    total: questions.length
});

export default calculateScore;
