package com.example.demo.model;

/**
 * Form-backed model for the greeting example.
 * Spring MVC binds submitted HTML fields to these properties.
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