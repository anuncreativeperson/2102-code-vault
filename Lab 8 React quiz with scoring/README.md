# Lab 8: React quiz with scoring
## Use React to create a nifty quiz website and complete the three objectives below
1. Update the score of the React quiz – refactor the scoring functionality into a controller folder.

2. Build on your current quiz system by adding a page.

3. Add testing. Functional testing as well as unit testing

# Introduction
Created for CSE2102. Lab 8 served as my intorduction to React. You'll find every objective completed to the best of my ability. Scoring was refactored and placed inside a controller folder. A new page was added that shows the results, this is place replaced the alerts that showed up every time you clicked on an answer or done. Both unit testing(scoreController.test.js) and functional testing(app.test.js) was added. The brifley mentioned 4th objective of making it look pretty can be seen in the changes to font size and color in the results page. Along with unique phrases for every possible test score to add humor, what has more beauty than good natural laughter (copium??)

Tech stack:\
React 18 \
Create React App via react-scripts\
JavaScript (ES6+), JSX\
CSS for styling\
JSON for quiz questions\
Class components and local React state\
Jest / React Testing Library for unit/component tests\
Mocha, Chai, and Selenium WebDriver for browser/system tests\
Web Vitals for performance reporting

<img width="915" height="724" alt="image" src="https://github.com/user-attachments/assets/5949ff6c-854b-4cf4-8af2-acb3276f8484" />

This works very similarly to Lab 7 with the MVC. 


# Installation Guide
## Please be aware this project requires java and maven downloaded and ready to work

To download this project: 
1. Click on the green code button
2. Click local and download the zip
3. Extract the zip into any place of your choosing (I typically go with Downloads as it is pretty easy to find)
4. Drag the folder to the IDE of your choice
5. Include your own node_modules folder, I purposefully kept it out for people who would want to use their own. 

# User Instructions
## All commands work in a powershell terminal

There are only three real commands you need to know for this
1. npm start
    -This will start up react
    -This opens the website onto localhost:8080
2. npm test -- --watchAll=false --runTestsByPath src/App.test.js 
    - this will run the functional tests in the terminal
    - each test has a description, so you know what they're testing

3. npm test -- --watchAll=false --runTestsByPath src/controller/scoreController.test.js 
    - this will activate the unit tests 
    - like the functional ones they also have their own description
