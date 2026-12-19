
// THIS CLASS IS OLD-LOOKING EXTRA STATE STUFF. It is not currently the main
// source of truth for the quiz, which keeps answers in Quiz.state instead.
// Keeping this here does not hurt much, but the quiz does not really use it.
class MyState {

   constructor() {
        this.my_score = 0;
        this.my_count = 0;
    }

    setScore(value) {
        this.my_score = value;
    }

    increment() {
        this.my_score = this.my_score +1;
    }

    zeroScore() {
        setScore(0);
   }

   getScore() {
        return this.my_score;
   }

} 

export default MyState;
