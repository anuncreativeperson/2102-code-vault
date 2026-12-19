# Pizza Hut Pizza Factory Pizza Period.
## create any pizza you want with four different "creation" stages each with unique dialogue

This project was created for CSE 2102 Intro to Software Development Lab 2
The goal was to create a pizza factory that uses the factory design pattern and LeiLiskov principle.
Fortunalty, it does both as all the pizza classes share the same interface and each class can "switch out" for one another depending on user input. 

## How it Works in short steps
1. It takes an input from the terminal using scanner (specfically a string)
2. Passes along that input as PizzaType to PizzaFactory via object creation and function calling
3. PizzaType is used to determine which switch case/pizza class to call
3a.If pizzatype doesn't activate any switch, the default activates and throws an illegal argument exception
4. Chosen pizza class obtains methods from interface PizzaMaking to have the four different "creation" stages
5. Chosen pizza class gets returned by PizzaFactory and turned into object Pizza
6. Pizza's 4 functions get called and display their outputs in the terminal. 

## User Installtion
1. Download the zip file 
2. Extract the files 
3. Upload the file to your favorite IDE
4. Compile using javac PizzaStore
5. Execute using java PizzaStore or your run button or ctrl + F5

## Planned Hotfixes/Additions
I want to add more unit tests and actually interesting scenarios for each pizza. 