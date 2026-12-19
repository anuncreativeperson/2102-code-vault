# Lab-4-Basic-HTTP-with-Python-Flask
## This lab’s goal is to give us understanding of how the HTTP protocol works. We will do this with Python Flask.

# Introduction
Created for CSE2102. Lab 4 served as my intorduction to Flask. This framework allows me to link python programs to webpages using HTTP protocols. In the files, you will find trial_division. This method takes in a integer and returns a list of factors, stopping at the first prime discovered. As the program continues, we use HTTP method POST to create data onto our webpage(it will also show up on our bash terminal). 


# Installation Guide
## Please be aware this project requires python and flask downloaded already to work

To download this project: 
1. Click on the green code button
2. Click local and download the zip
3. Extract the zip into any place of your choosing (I typically go with Downloads as it is pretty easy to find)
4. Drag the folder to the IDE of your choice

# User Instructions
## You must have a bash terminal and a python terminal open!

There are only three real commands you need to know for this
1. python3 httpflask.py starts up the program
2. curl -X POST -H "Content-Type: application/json" -d '{"InInt":12}' http://localhost:5000/submit
    - This works in the bash terminal, it will send an int to the program and return a list
    - You can modify what int by changing ["InInt": <mark>int</mark>] 
3. python3 httpflask.py runs the unit tests