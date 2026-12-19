package com.example.demo.model;

/**
 * Simple form data for the greeting example. Spring grabs matching HTML fields
 * and shoves them into this object. It mostly works, don't question it.
 */
public class Greeting {
    private long id;
    private String content;
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getContent() { 
        return content; 
    }
    public void setContent(String content) { this.content = content; }
}