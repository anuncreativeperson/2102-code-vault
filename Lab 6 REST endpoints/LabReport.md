In this lab, we were tasked with using REST endpoints with a Spring Java system to compute:
1. The quality of passwords
2. A basic email address validity check

Fortunately, objective 2 was created beforehand. All that was left was to password quality checker. 

By creating the endpoint /PasswordStrength, we can pass passwords with a variety of different characters using a curl cmd and have the program check whether it contains every category of character, and if not, then the program will return a print statement detailing what categories are missing. 

