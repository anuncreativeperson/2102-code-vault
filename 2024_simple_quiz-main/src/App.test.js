import { render, screen } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import App from './App';
import questions from './model/basic_questions.json';

afterEach(() => {
  jest.restoreAllMocks();
});

test('every answer choice can be selected', async () => {
  render(<App />);

  for (const question of questions) {
    for (const answer of question.answers) {
      const choice = screen.getByRole('radio', { name: answer.answer });
      await userEvent.click(choice);
      expect(choice).toBeChecked();
    }
  }
});

test('changing a choice updates the score for that question', async () => {
  render(<App />);

  await userEvent.click(screen.getByRole('radio', { name: 'Hartford' }));
  await userEvent.click(screen.getByRole('radio', { name: 'Stamford' }));
  await userEvent.click(screen.getByRole('button', { name: 'Done' }));

  expect(screen.getByText('Your score: 0 / 4')).toBeInTheDocument();
});

test('clicking Done opens the results screen without showing an alert', async () => {
  const alertMock = jest.spyOn(window, 'alert').mockImplementation(() => {});
  const expectedResults = [
    { score: 0, message: 'The Miles Morales method still gets you a zero yknow' },
    { score: 1, message: 'Did you crack open a single book?' },
    { score: 2, message: 'A little more studying next time' },
    { score: 3, message: 'Hey! Not bad :D' },
    { score: 4, message: 'You did your best...and were the best!!' }
  ];
  const correctAnswers = ['Hartford', '4', 'prime', 'Human'];

  for (const { score, message } of expectedResults) {
    const { unmount } = render(<App />);

    for (let index = 0; index < score; index += 1) {
      await userEvent.click(screen.getByRole('radio', { name: correctAnswers[index] }));
    }

    await userEvent.click(screen.getByRole('button', { name: 'Done' }));

    expect(screen.getByRole('heading', { name: 'Quiz Results' })).toBeInTheDocument();
    expect(screen.getByText(`Your score: ${score} / 4`)).toBeInTheDocument();
    expect(screen.getByText(message)).toBeInTheDocument();
    unmount();
  }

  expect(alertMock).not.toHaveBeenCalled();
});
