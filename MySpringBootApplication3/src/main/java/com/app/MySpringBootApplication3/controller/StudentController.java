package com.app.MySpringBootApplication3.controller;

import com.app.MySpringBootApplication3.model.Student;
import com.app.MySpringBootApplication3.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Display homepage and all students
    @GetMapping("/")
    @ResponseBody
    public String home() {

        List<Student> students =
                studentService.getAllStudents();

        StringBuilder html = new StringBuilder();

        html.append("""
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Student Management System</title>

                    <style>
                        body {
                            font-family: Arial;
                            margin: 40px;
                            background: #f4f4f4;
                        }

                        h1, h2 {
                            color: #222;
                        }

                        table {
                            width: 100%;
                            border-collapse: collapse;
                            background: white;
                        }

                        th, td {
                            padding: 12px;
                            border: 1px solid #ccc;
                            text-align: center;
                        }

                        th {
                            background: #2563eb;
                            color: white;
                        }

                        form {
                            background: white;
                            padding: 20px;
                            margin: 20px 0;
                        }

                        input {
                            padding: 8px;
                            margin: 5px;
                        }

                        button {
                            padding: 9px 16px;
                            background: #2563eb;
                            color: white;
                            border: none;
                            cursor: pointer;
                        }

                        a {
                            color: red;
                        }
                    </style>
                </head>

                <body>

                <h1>Student Management System</h1>

                <h2>All Students</h2>

                <table>
                    <tr>
                        <th>Roll No</th>
                        <th>Name</th>
                        <th>Department</th>
                        <th>Year</th>
                        <th>CGPA</th>
                        <th>City</th>
                        <th>Action</th>
                    </tr>
                """);

        // Display student records
        for (Student student : students) {

            html.append("<tr>");

            html.append("<td>")
                    .append(student.getRollNo())
                    .append("</td>");

            html.append("<td>")
                    .append(student.getName())
                    .append("</td>");

            html.append("<td>")
                    .append(student.getDepartment())
                    .append("</td>");

            html.append("<td>")
                    .append(student.getYear())
                    .append("</td>");

            html.append("<td>")
                    .append(student.getCgpa())
                    .append("</td>");

            html.append("<td>")
                    .append(student.getCity())
                    .append("</td>");

            html.append("<td>")
                    .append("<a href='/delete/")
                    .append(student.getRollNo())
                    .append("'>Delete</a>")
                    .append("</td>");

            html.append("</tr>");
        }

        html.append("""
                </table>

                <h2>Add New Student</h2>

                <form action="/add" method="post">

                    Roll Number:
                    <input type="number" name="rollNo" required>
                    <br>

                    Name:
                    <input type="text" name="name" required>
                    <br>

                    Department:
                    <input type="text" name="department" required>
                    <br>

                    Year:
                    <input type="number" name="year" required>
                    <br>

                    CGPA:
                    <input type="number" step="0.01" name="cgpa" required>
                    <br>

                    City:
                    <input type="text" name="city" required>
                    <br>

                    <button type="submit">Add Student</button>

                </form>

                <h2>Search Student</h2>

                <form action="/search" method="get">

                    Enter Roll Number:
                    <input type="number" name="rollNo" required>

                    <button type="submit">Search</button>

                </form>

                </body>
                </html>
                """);

        return html.toString();
    }

    // Add student
    @PostMapping("/add")
    public String addStudent(@ModelAttribute Student student) {

        String result = studentService.addStudent(student);

        System.out.println(result);

        return "redirect:/";
    }

    // Search student
    @GetMapping("/search")
    @ResponseBody
    public String searchStudent(@RequestParam int rollNo) {

        Student student =
                studentService.getStudentByRollNo(rollNo);

        if (student == null) {

            return "<h2>Student not found!</h2>"
                    + "<a href='/'>Go Back</a>";
        }

        return "<h2>Student Found</h2>"
                + "<p>Roll Number: " + student.getRollNo() + "</p>"
                + "<p>Name: " + student.getName() + "</p>"
                + "<p>Department: " + student.getDepartment() + "</p>"
                + "<p>Year: " + student.getYear() + "</p>"
                + "<p>CGPA: " + student.getCgpa() + "</p>"
                + "<p>City: " + student.getCity() + "</p>"
                + "<a href='/'>Go Back</a>";
    }

    // Delete student
    @PostMapping("/delete/{rollNo}")
    public String deleteStudent(@PathVariable int rollNo) {

        String result = studentService.deleteStudent(rollNo);

        System.out.println(result);

        return "redirect:/";
    }
}
