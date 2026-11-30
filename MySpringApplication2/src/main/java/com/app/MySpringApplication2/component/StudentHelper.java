package com.app.MySpringApplication2.component;

import org.springframework.stereotype.Component;

@Component
public class StudentHelper {

    public String getWelcomeMessage() {

        return "Welcome to Student Management System";
    }

    public String getApplicationName() {

        return "MySpringApplication2";
    }
}
