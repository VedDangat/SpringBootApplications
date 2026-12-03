package com.app.MySpringBootApplication5.controller;

import com.app.MySpringBootApplication5.model.Student;
import com.app.MySpringBootApplication5.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/")
    @ResponseBody
    public String home() {

        return """
                <html>
                <head>
                    <title>Student Registration</title>
                    <style>
                        body {
                            font-family: Arial;
                            background: #eef2f7;
                            padding: 40px;
                        }

                        .container {
                            width: 400px;
                            margin: auto;
                            background: white;
                            padding: 25px;
                            border-radius: 10px;
                        }

                        input {
                            width: 95%;
                            padding: 10px;
                            margin: 8px 0 15px;
                        }

                        button {
                            width: 100%;
                            padding: 12px;
                            background: blue;
                            color: white;
                            border: none;
                            cursor: pointer;
                        }
                    </style>
                </head>

                <body>

                <div class="container">

                    <h2>Student Registration Form</h2>

                    <form action="/register" method="post">

                        Name:
                        <input type="text" name="name" required>

                        Email:
                        <input type="email" name="email" required>

                        Department:
                        <input type="text" name="department" required>

                        Year:
                        <input type="number" name="year" required>

                        CGPA:
                        <input type="number" step="0.01"
                               name="cgpa" required>

                        City:
                        <input type="text" name="city" required>

                        <button type="submit">
                            Register Student
                        </button>

                    </form>

                </div>

                </body>
                </html>
                """;
    }

    @PostMapping("/register")
    @ResponseBody
    public String registerStudent(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String department,
            @RequestParam int year,
            @RequestParam double cgpa,
            @RequestParam String city) {

        Student student = new Student();

        student.setName(name);
        student.setEmail(email);
        student.setDepartment(department);
        student.setYear(year);
        student.setCgpa(cgpa);
        student.setCity(city);

        studentService.addStudent(student);

        return """
                <html>
                <body style="font-family:Arial;text-align:center;margin-top:100px;">
                    <h2 style="color:green;">
                        Student Registered Successfully!
                    </h2>
                    <a href="/">Register Another Student</a>
                </body>
                </html>
                """;
    }
}
