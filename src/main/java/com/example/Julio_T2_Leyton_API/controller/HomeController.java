package com.example.Julio_T2_Leyton_API.controller;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "home"; // o "index" si tienes home.html o index.html en templates
    }
}





