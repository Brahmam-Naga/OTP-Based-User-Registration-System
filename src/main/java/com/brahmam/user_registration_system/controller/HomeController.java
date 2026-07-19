package com.brahmam.user_registration_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller

public class HomeController {
    @GetMapping("/register")
    public String registerPage()
    {
        return "register";
    }
}
