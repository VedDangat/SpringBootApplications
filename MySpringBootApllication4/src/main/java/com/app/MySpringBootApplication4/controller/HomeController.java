package com.app.MySpringBootApplication4.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @Value("${app.message}")
    private String message;

    @Value("${app.environment}")
    private String environment;

    @GetMapping("/")
    public String home() {

        return "<html>" +
                "<body style='font-family:Arial; text-align:center; margin-top:100px;'>" +
                "<h1>" + message + "</h1>" +
                "<h3>Current Profile: " + environment + "</h3>" +
                "</body>" +
                "</html>";
    }
}