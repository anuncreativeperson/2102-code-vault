In this lab, we were tasked with sprucing up the quiz website on Professor Bradford's github
This includes completing the tasks:

1. You must add unit tests for the models
2. You should make this look better
3. Add some useful features
4. Of course, this must use Thymeleaf with Spring-boot (this is kid of a given already)

Tech Stack:
Java 17\
Spring Boot 3.3.5\
Spring MVC / Spring Web\
Thymeleaf\
HTML5 and CSS\
Maven\
Spring Boot Test\
Lombok\
Server on port 8080\

<img width="662" height="931" alt="image" src="https://github.com/user-attachments/assets/54b0d149-4795-41b6-97bc-362131db05d3" />

Fortunately, most of the files were created beforehand. Including the Model View Controller. This essentially has the code take the state of the code, gets a question depending on what the count (what question number we're on) and has it get rendered onto the screen (while updating the number for the next question). User answers the questions, in which, their answer gets compared to the actual answer and recorded.  

Going in order of the tasks above, I added unit tests in WebsiteApplicationTests.java (although this was done near the end despite being first). Using CSS, I centered every endpoint but the home one as it didnt hold anything useful. This way the user doesn't have to look into the top left corner anymore. The feature I added was a answer page, this way the user can see what they got on the quiz and what the correct answer was.
