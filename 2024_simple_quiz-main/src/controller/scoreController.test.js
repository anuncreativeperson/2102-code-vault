import questions from '../model/basic_questions.json';
import calculateScore from './scoreController';

describe('quiz answer key', () => {
    const expectedAnswers = {
        'What is the capital of Connecticut?': 'Hartford',
        'What is the square root of 16?': '4',
        'What type of number is 101?': 'prime',
        'What are you?': 'Human'
    };

    test.each(Object.entries(expectedAnswers))('%s has the correct answer %s', (questionText, answerText) => {
        const question = questions.find(({ question }) => question === questionText);

        expect(question).toBeDefined();
        expect(question.answers.filter(({ isCorrect }) => isCorrect)).toEqual([
            { answer: answerText, isCorrect: true }
        ]);
    });

    test('covers every quiz question', () => {
        expect(Object.keys(expectedAnswers)).toHaveLength(questions.length);
        expect(questions.map(({ question }) => question).sort()).toEqual(
            Object.keys(expectedAnswers).sort()
        );
    });
});

describe('calculateScore', () => {
    test('counts correct answers and includes unanswered questions in the total', () => {
        expect(calculateScore(questions, {
            1: true,
            2: false
        })).toEqual({ score: 1, total: questions.length });
    });

    test('returns zero for no selected answers', () => {
        expect(calculateScore(questions, {})).toEqual({
            score: 0,
            total: questions.length
        });
    });

    test('replaces a question answer rather than counting repeated attempts', () => {
        const answers = { 1: true };
        answers[1] = false;

        expect(calculateScore(questions, answers)).toEqual({
            score: 0,
            total: questions.length
        });
    });
});
