# Lab-6-REST-endpoints
## This lab’s goal is to use REST endpoints with a Spring Java system to compute:
1. The quality of passwords
2. A basic email address validity check

# Introduction
Created for CSE2102. Lab 6 served as my intorduction to Springboot. In the files, you will find MyRestController.java. This file contains the endpoint "./PasswordStrength", this makes evaluates the four categories every password needs to be secure (This is uppercase/lowercase letters, symbols and numbers). Inits them as false, and checks your password for any of the categories, changing their values to true if they appear. Once completed, if you have all categories a print statement saying "Valid Password :D" will appear, otherwise you will be told what categories need to be added in your password to make it secure. 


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
    -This will be done in the first terminal 
2. curl.exe -X POST "http://localhost:8080/PasswordStrength?password=Hello123!" 
    - This works in the second terminal
    - You can modify what int by changing ["password=": <mark>"new password here"</mark>] 
3. ./mvnw.cmd test runs all the unit tests!
