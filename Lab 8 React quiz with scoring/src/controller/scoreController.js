// CONTROLLER = the score helper. It looks at each question and checks whether
// the matching answer in memory says true. It only counts correct answers.
const calculateScore = (questions, answers) => ({
    score: questions.reduce(
        (totalScore, question) => totalScore + (answers[question.id] === true ? 1 : 0),
        0
    ),
    total: questions.length
});

export default calculateScore;
