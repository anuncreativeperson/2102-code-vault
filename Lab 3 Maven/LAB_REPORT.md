Lab 3 objective: 
--Reorganize the structure of Lab 2 into a maven project. 

I created a seperate repo for this project, opened a new codespace and used the command " mvn archetype:generate -DarchetypeGroupId=org.apache.maven.archetypes -DarchetypeArtifactId=maven-archetype-simple -DarchetypeVersion=1.5 " to create the file structure. This promted to enter a groupId, artifactId, version, and package. Once entered the maven project would create itself. 

After that, I downloaded Lab 2's zip file, extracted the contacts and imported the files by dragging the folder into the explorer section. All that was left to do was drag my lab 2's main file into Maven's main file, lab 2's test file into Maven's file, and then write Package PrettyPizza; into every one of the imported files. The most complicated part was ensuring jar files worked with the program. While Junit was built in, I had to manually change the pom file's depedency section to include hamcrest. 




Lab 2 objective: 
--Build a pizza factory using a Java factory pattern. 
--Also, to create an interesting scenario for running the pizza factory

The pizza factory outputs a few pizza options in the terminal and takes an input using Scanner and passes it along to PizzaFactory as pizzatype. PizzaType is used in the Switch statement as the variable that decides what pizza you choose. From there it goes to your pizza's class and constructs your pizza using the functions it inherited from PizzaMaking. It returns the constructed pizza back to PizzaStore where it proceeds to call your pizza's function one by one, outputting the results into the terminal. 

The only notable implementations I can think of is Scanner for input reading. Last time, I found out many of my friends decided to hardcode their solutions using the example provided in Lab 1. I believe this time there will be more usage of scanner since there isn't an example to follow in this one. If it counts, I tried to add funny scenarios in each of pizza classes. Although the extent of this is just me changing the output string. 

Testing was difficult in this one, but before I get there, let me explain my edge cases. Since the code takes an input from the terminal that is where i must focus. In this case, the edge cases would be anything that isn't be a string or an option from the menu. Fortunately, the code already breaks if you try to input ints into test cases since the code is made for strings. Even so, what the characters 123 or options not on the menu. Luckily in the switch there is a default case for anything that isn't a pizza, so it triggers a IllegalArguementException and returns a lil note saying "Invalid pizza type: " + pizzatype. It works the same in the edge cases. Actually testing the outputs of each case was tricky because of the void function, I can't actually check for returns using test cases. Nor can I check if each case is the same object as the one outputted because they won't be. That's why you'll see a test using the assertNotSame and it passes. Although that doesn't tell you much really. 

All in all this lab was a really big step up from Lab 1, not only did we have to use a design pattern we didn't learn in class (as of writing this, I haven't been able to attend the last two classes where i'm assuming they were taught so I'm working off the knowledge from last week). We also had less instructions to go off of. Oh right, we had to use Liskov Principal. I believe my code achieves this since Pizza, the final object we call on can be replaced by any one of the pizza classes(which all share one interface so boom factory design pattern). It all depends on what input the user placed into PizzaType. With that said, this wraps the lab report. Below will be some resources I used to help. 

All types of Asserts -- https://junit.org/junit4/javadoc/latest/org/junit/Assert.html 
Scanner GeeksforGeeks -- https://www.geeksforgeeks.org/java/scanner-class-in-java/
Used to clarify switches -- https://www.geeksforgeeks.org/java/decision-making-javaif-else-switch-break-continue-jump/

Also the factory design pattern and Design Pattern slides. 