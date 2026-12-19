package com.example.demo.model;

/**
 * A plain wrapper around the question text. Not fancy, but Thymeleaf likes
 * getting model objects like this.
 */
public class MyString {

    private String myString;

    public void setMyString(String s) {
        myString = s;
    }
    public String getMyString() {
        return myString;
    }
}

