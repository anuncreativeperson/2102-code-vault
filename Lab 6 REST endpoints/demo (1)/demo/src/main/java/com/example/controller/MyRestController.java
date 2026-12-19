package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RequestParam;  
import org.springframework.web.bind.annotation.RequestBody;  


// REST (Representational State Transfer) uses HTTP methods and resource URLs
// to exchange data. This controller exposes REST endpoints to HTTP clients.
// @RestController combines @Controller with response-body behavior, so methods
// return data (such as String responses) instead of view names.
@RestController 
public class MyRestController {

  // @GetMapping exposes this method as a GET request at "/".
  // GET is used to retrieve data; this endpoint returns HTTP 200 (OK).
  @GetMapping(path="/")
  @ResponseStatus(HttpStatus.OK)
  public String getRoot() {
      return "Good day!";
  }

  // @PostMapping exposes this method as a POST request at "/say-hi-back".
  // POST is used to submit or perform an action. The "data" value comes from
  // the URL query string through @RequestParam.
  //  curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/say-hi-back?data=Hi_there
  @PostMapping(path="/say-hi-back", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String say_hi_back(@RequestParam(value = "data", // @RequestBody  @RequestParam
    defaultValue = "Enjoy␣your␣day!\n") String data) {
    return "Echo: " + data;
  }

  // This POST endpoint reads the "email" query parameter and returns a result.
  // @ResponseStatus(HttpStatus.CREATED) reports HTTP 201 because the endpoint
  // handles a newly submitted validation request.
  //curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/email-address-valid?email="alan@ias.edu"
  //curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/email-address-valid?email="alan@iasedu"
  @PostMapping(path="/email-address-valid", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String isEmailValid(@RequestParam(value = "email") String email) {
    String data = "";
    if (email.contains("@") && email.contains(".")) {
      data = "Valid email address.";
    } else {
      data = "Invalid email address.";
    }   
    return "Email check: " + email + " is " + data + "\n";
  }
//---------------------------------------------------------------------------------------------------------------

  // This POST endpoint validates password strength from a "password" query
  // parameter and returns either a success message or a list of missing categories.
  // It demonstrates that REST endpoint methods can contain normal Java application logic.
  @PostMapping(path = "/PasswordStrength")
  @ResponseStatus(HttpStatus.CREATED)
  public String passwordStrength(@RequestParam String password) {

    //set unique character catagories to false
    boolean hasUpper = false;           
    boolean hasLower = false;
    boolean hasDigit = false;
    boolean hasSymbol = false;

    //discovers whether the passed password contains a unique character catagory
    for (char c : password.toCharArray()) {   
        if (Character.isUpperCase(c)) {
            hasUpper = true;
        } else if (Character.isLowerCase(c)) {
            hasLower = true;
        } else if (Character.isDigit(c)) {
            hasDigit = true;
        } else {
            hasSymbol = true;
        }
    }

    //if password contains all catagories, then its a secure password
    if (hasUpper && hasLower && hasDigit && hasSymbol) {  
        return "Valid password :D";
    }

     //Otherwise it'll let you know what needs to be added to make it secure
    StringBuilder msg = new StringBuilder("Password is missing: ");

    if (!hasUpper) msg.append("uppercase letter, ");
    if (!hasLower) msg.append("lowercase letter, ");
    if (!hasDigit) msg.append("number, ");
    if (!hasSymbol) msg.append("symbol, ");

    // Remove trailing ", "
    msg.setLength(msg.length() - 2);

    return msg.toString();
  }
}

// run ./mvnw spring-boot:run
// test ./mvnw.cmd test