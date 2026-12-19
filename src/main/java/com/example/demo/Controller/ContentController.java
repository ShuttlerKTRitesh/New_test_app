package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.Model.MyAppUser;
import com.example.demo.Model.MyAppUserService;


@Controller 
public class ContentController {

    private final MyAppUserService myAppUserService;

    // Constructor injection
    public ContentController(MyAppUserService myAppUserService) {
        this.myAppUserService = myAppUserService;
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/req/signup")
    public String signup(){
        System.out.println("SIGNUP CONTROLLER REACHED");
        return "signup";
    }


    @PostMapping("/req/signup")
    public String createUser(MyAppUser user) {

        myAppUserService.registerUser(user);

        return "redirect:/login";
    }
    
}
