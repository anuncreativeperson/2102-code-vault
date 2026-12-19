package com.example.demo.controller;

import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Greeting;
import com.example.demo.model.MyString;
import com.example.demo.model.GetQuestion;
import com.example.demo.model.Count;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.model.questions.*;

// Retain quiz state in the browser session across multiple HTTP requests.
@SessionAttributes({"count", "answerHistory"})

/**
 * MVC controller for the web pages and form submissions.
 * It receives HTTP requests, coordinates model objects, and selects
 * Thymeleaf templates to render.
 */
@Controller 
public class HomeController { 

	// GET /: render the static welcome page.
	@GetMapping("/") 
	public String home() { 
		return "home";  // for home.html 
	} 

	// GET /greeting: create form-backed model objects and render greeting.html.
	@GetMapping("/greeting")
		public String greetingForm(Model model) {
			Count count = new Count();
			count.count = count.count + 1;
			model.addAttribute("greeting", new Greeting());
			model.addAttribute("count", new Count());
			
			return "greeting";
	}

	// POST /greeting: bind submitted form fields to model objects and render the result.
	@PostMapping("/greeting")
	public String greetingSubmit(@ModelAttribute Greeting greeting, @ModelAttribute Count count, Model model) {
		model.addAttribute("greeting", greeting);
		model.addAttribute("count", count);
		return "result";
  	}

	// GET /get_question: retrieve quiz state, select a question, and render question.html.
	@GetMapping({"/get_question", "/get-question"})
	public String questionForm(Model model) {
		Count count = model.containsAttribute("count") ? (Count) model.getAttribute("count") : new Count();
		count.count = count.count + 1;
		System.out.println("Count is " + count.getCount());	
		model.addAttribute("count", count);
		if (!model.containsAttribute("answerHistory")) {
			model.addAttribute("answerHistory", new AnswerHistory());
		}
		
		MyString myStringObject = model.containsAttribute("myString") ? (MyString) model.getAttribute("myString") : new MyString();
		GetQuestion getQuestion = new GetQuestion();
		myStringObject.setMyString(getQuestion.nextQuestion(count.getCount()).getQuestion());
		model.addAttribute("myString", myStringObject );

		return "question";
	}

	// POST /get_question: compare submitted answer with the correct answer,
	// advance quiz state, and record a detailed answer-history entry.
	@PostMapping({"/get_question", "/get-question"})
	public String questionFormPOST(	@ModelAttribute("count") Count count, 
									@ModelAttribute("myString") MyString myStringObject, 
									@RequestParam String answer, 
									Model model) {
		System.out.println("The answer is " + answer);
		
		GetQuestion getQuestion = new GetQuestion();
		QuestionTrueFalse qtf = getQuestion.nextQuestion(count.count);
		model.addAttribute("QuestionTrueFalse", qtf);
		
		System.out.println("Count is " + count.getCount());	

		count.count = count.count + 1;
		model.addAttribute("count", count);
		
		myStringObject.setMyString(getQuestion.nextQuestion(count.count).getQuestion());
		model.addAttribute("myString", myStringObject );

		// Compare Boolean values correctly (avoid reference equality)
		Boolean answerBool = Boolean.valueOf(answer);
		boolean correct = answerBool.equals(qtf.getAnswer());
		AnswerHistory answerHistory = model.containsAttribute("answerHistory")
				? (AnswerHistory) model.getAttribute("answerHistory")
				: new AnswerHistory();
		answerHistory.getAnswers().add(new AnswerRecord(qtf.getQuestion(), answerBool, qtf.getAnswer(), correct));
		model.addAttribute("answerHistory", answerHistory);

		if (correct) {
			System.out.println("Correct!");
		} else {
			System.out.println("Wrong!");
		}		
		
		return "question";
	}

	// GET /answers: calculate the score and provide answer history to answers.html.
	@GetMapping("/answers")
	public String answers(Model model) {
		AnswerHistory answerHistory = model.containsAttribute("answerHistory")
				? (AnswerHistory) model.getAttribute("answerHistory")
				: new AnswerHistory();
		model.addAttribute("answerHistory", answerHistory);

		int score = 0;
		for (AnswerRecord answer : answerHistory.getAnswers()) {
			if (answer.isCorrect()) {
				score++;
			}
		}
		model.addAttribute("score", score);
		model.addAttribute("totalAnswered", answerHistory.getAnswers().size());
		return "answers";
	}

	// Session-scoped container for the user's submitted answer records.
	public static class AnswerHistory {
		private final java.util.List<AnswerRecord> answers = new java.util.ArrayList<>();

		public java.util.List<AnswerRecord> getAnswers() {
			return answers;
		}
	}

	// One answer attempt, including the question and whether it was correct.
	public static class AnswerRecord {
		private final String question;
		private final Boolean userAnswer;
		private final Boolean correctAnswer;
		private final boolean correct;

		public AnswerRecord(String question, Boolean userAnswer, Boolean correctAnswer, boolean correct) {
			this.question = question;
			this.userAnswer = userAnswer;
			this.correctAnswer = correctAnswer;
			this.correct = correct;
		}

		public String getQuestion() {
			return question;
		}

		public Boolean getUserAnswer() {
			return userAnswer;
		}

		public Boolean getCorrectAnswer() {
			return correctAnswer;
		}

		public boolean isCorrect() {
			return correct;
		}
	}

}
