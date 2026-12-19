// App is basically the page frame. It does not know much, it just puts the Quiz
// on the screen. The Quiz handles all the actual question stuff.
import logo from './logo.svg';
import './App.css';
import Quiz from './components/Quiz.js';

function App() {
  return (
    <div className="App">
      <header className="App-header">
       <Quiz />
       
      </header>
    </div>
  );
}

export default App;
