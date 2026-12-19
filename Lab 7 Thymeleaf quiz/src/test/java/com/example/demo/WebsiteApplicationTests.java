package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.example.demo.model.Count;
import com.example.demo.model.Greeting;
import com.example.demo.model.MyString;
import com.example.demo.model.questions.QuestionTrueFalse;

class WebsiteApplicationTests {

	@Test
	void greetingStoresIdAndContent() {
		Greeting greeting = new Greeting();

		greeting.setId(42L);
		greeting.setContent("Hello");

		assertEquals(42L, greeting.getId());
		assertEquals("Hello", greeting.getContent());
	}

	@Test
	void countStartsAtZeroAndReturnsItsValue() {
		Count count = new Count();

		assertEquals(0, count.getCount());

		count.count = 3;
		assertEquals(3, count.getCount());
	}

	@Test
	void myStringStoresAndReturnsValue() {
		MyString value = new MyString();

		value.setMyString("quiz");

		assertEquals("quiz", value.getMyString());
	}

	@Test
	void questionTrueFalseStoresAndReturnsValues() {
		QuestionTrueFalse question = new QuestionTrueFalse("Example?", true);

		assertEquals("Example?", question.getQuestion());
		assertEquals(true, question.getAnswer());

		question.setQuestion("Updated?");
		question.setAnswer(false);

		assertEquals("Updated?", question.getQuestion());
		assertEquals(false, question.getAnswer());
	}
}
