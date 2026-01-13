package com.example.PersonalBlog.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@SuppressWarnings("unused")
public class LoginController {

    @GetMapping("/login")
    @SuppressWarnings("unused")
    public String login() {
        return "login";
    }
}
