package com.example.restcontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserRestController {

    @GetMapping("/admin")
    public String admin(){
        return "Welcome admin (:";
    }

    @GetMapping("/user")
    public String user(){
        return " Welcome user (:";
    }

    @GetMapping("/")
    public String welcome(){
        return "Welcome...!";
    }
}
