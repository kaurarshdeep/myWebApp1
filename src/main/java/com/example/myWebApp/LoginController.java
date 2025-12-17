package com.example.myWebApp;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @RequestMapping("/login")
    public String log(){
        return "This is login page & the mapping is done by spring internally";
    }
}
