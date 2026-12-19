package com.example.demo.model;

/**
 * Thin model wrapper used to pass the selected question text to Thymeleaf.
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

