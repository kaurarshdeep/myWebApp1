package com.example.myWebApp;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller // says we need layout also , so either user response body or restcontroller
@RestController
public class HomeController {
  //@ResponseBody
  @RequestMapping("/") // name for host
    public String greet(){
      System.out.println("Hi it is working");
       return "Hi, welcome to server";

    }
}
