// THE QUIZ LIVES HERE. It shows the questions, remembers which answers the user
// picks, then swaps in the results screen after the Done button. No need to be
// a genius to follow it: state = memory, render = what is currently on screen.
import React from 'react';
import quizPageStyle from '../QuizPageStyle';
import my_questions from '../model/basic_questions.json';
import calculateScore from '../controller/scoreController';
import QuizResults from './QuizResults';

class Quiz extends React.Component {

    state = {
        answers: {},
        submitted: false
    };
    
    handleAnswerChange = (questionId, isCorrect) => {
        this.setState((state) => ({
            answers: {
                ...state.answers,
                [questionId]: isCorrect
            }
        }));
    };

    handleSubmit = () => {
        this.setState({ submitted: true });
    }
    
    render() {
        const { score, total } = calculateScore(my_questions, this.state.answers);

        if (this.state.submitted) {
            return <QuizResults score={score} total={total} />;
        }

        return(
           <div style={quizPageStyle}>
            <h1>My Questions</h1>
                {my_questions.map((quest) => (
                <div id="outer-div" key={quest.id}> 
                    <h2>{quest["question"]}</h2>
                        {quest["answers"].map((ans) => (
                            <div id="mid-div" key={ans.answer}>
                                <label>
                                <input  
                                        type = "radio"
                                        name = { quest["id"] }
                                        onChange = {() => this.handleAnswerChange(quest.id, ans.isCorrect)}
                                        value = { ans["isCorrect"] } /> 
                                    { ans["answer"] }
                                </label> 
                                <br />
                            </div>
                        ))}
                    
                </div>
                ))}
                 <br />
                <button onClick={this.handleSubmit} >Done</button>
        </div>
        );
    }
}

export default Quiz;