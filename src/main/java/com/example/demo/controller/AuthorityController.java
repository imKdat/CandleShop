package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AuthorityController {
    @GetMapping("/login")
    public String login() {
        return "user/login";
    }

    @GetMapping("/")
    public String index() {
        return "user/index";
    }

    @GetMapping("/404")
    public String error() {
        return "user/error";
    }

}
