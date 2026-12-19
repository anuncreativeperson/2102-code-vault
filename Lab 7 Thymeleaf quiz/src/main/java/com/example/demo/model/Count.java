package com.example.demo.model;

/**
 * Just a small number box for where the quiz is. Thymeleaf can see it through
 * the controller, because that's how these two have agreed to talk.
 */
public class Count {

    public int count = 0;

    public int getCount() {
        return count;
    }

};

