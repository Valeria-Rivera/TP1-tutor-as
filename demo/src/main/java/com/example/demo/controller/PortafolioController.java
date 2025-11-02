package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PortafolioController {

    @GetMapping("/Portafolio")
    public String portafolio() {
        return "portafolio";
    }

    @GetMapping("/tabla")
    public String tabla() {
        return "tabla";
    }
}
