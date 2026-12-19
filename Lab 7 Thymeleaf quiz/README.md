# Lab-7-Thymeleaf Quiz
## This lab’s goal is to complete the quiz website
1. You must add unit tests for the models
2. You should make this look better
3. Add some useful features
4. Of course, this must use Thymeleaf with Spring-boot

# Introduction
Created for CSE2102. Lab 7 served as practice with Springboot and thymeleaf. In the files, you will find HomeController.java. This file contains the endpoint "/greeting", "/get_question" and "/answers". Greeting saves an id and message, get_question places a quiz in front of the user. Answers tells the user how many of the questions they got right or wrong. This program uses css (style.css is the file name) to center everything, so that it looks better. The home page or / wasn't changed as it holds no useful info. 


# Installation Guide
## Please be aware this project requires java and maven downloaded and ready to work

To download this project: 
1. Click on the green code button
2. Click local and download the zip
3. Extract the zip into any place of your choosing (I typically go with Downloads as it is pretty easy to find)
4. Drag the folder to the IDE of your choice

# User Instructions
## You can have two bash terminals open

There are only three real commands you need to know for this
1. ./mvnw spring-boot:run
    -This will start up spring boot
2. ./mvnw.cmd test runs all the unit tests!

Once springboot is up, you can go to localhost:8080 in your browswer of your choosing, under will be a list of endpoints you can play with 
http://localhost:8080/greeting
http://localhost:8080/get_question
http://localhost:8080/answers
