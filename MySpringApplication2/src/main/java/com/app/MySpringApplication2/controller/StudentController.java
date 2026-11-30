package com.app.MySpringApplication2.controller;

import com.app.MySpringApplication2.component.StudentHelper;
import com.app.MySpringApplication2.model.Student;
import com.app.MySpringApplication2.service.StudentService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class StudentController {

    private final StudentService studentService;
    private final StudentHelper studentHelper;

    // Constructor injection
    public StudentController(StudentService studentService,
                             StudentHelper studentHelper) {

        this.studentService = studentService;
        this.studentHelper = studentHelper;
    }

    // Display all students
    @GetMapping("/")
    @ResponseBody
    public String home() {

        List<Student> students = studentService.getAllStudents();

        StringBuilder html = new StringBuilder();

        html.append("""
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Student Management System</title>

                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            background: #f2f4f8;
                            padding: 30px;
                        }

                        h1, p {
                            text-align: center;
                        }

                        h1 {
                            color: #243b64;
                        }

                        table {
                            width: 100%;
                            border-collapse: collapse;
                            background: white;
                            margin-top: 25px;
                        }

                        th, td {
                            border: 1px solid #ddd;
                            padding: 12px;
                            text-align: center;
                        }

                        th {
                            background: #243b64;
                            color: white;
                        }

                        tr:nth-child(even) {
                            background: #eee;
                        }

                        form {
                            background: white;
                            padding: 20px;
                            margin-top: 25px;
                            border-radius: 8px;
                        }

                        input {
                            padding: 10px;
                            margin: 6px;
                        }

                        button {
                            background: #243b64;
                            color: white;
                            padding: 10px 18px;
                            border: none;
                            cursor: pointer;
                        }

                        .delete {
                            color: red;
                        }

                        .section {
                            color: #243b64;
                            margin-top: 30px;
                        }
                    </style>
                </head>

                <body>
                """);

        html.append("<h1>Student Management System</h1>");

        html.append("<p>")
                .append(studentHelper.getWelcomeMessage())
                .append("</p>");

        html.append("""
                <h2 class="section">Student Records</h2>

                <table>
                    <tr>
                        <th>Roll No.</th>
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

            html.append("<td><a class='delete' href='/delete/")
                    .append(student.getRollNo())
                    .append("'>Delete</a></td>");

            html.append("</tr>");
        }

        html.append("""
                </table>

                <h2 class="section">Add New Student</h2>

                <form action="/add" method="post">

                    Roll Number:
                    <input type="number" name="rollNo" required>

                    Name:
                    <input type="text" name="name" required>

                    Department:
                    <input type="text" name="department" required>

                    Year:
                    <input type="number" name="year" required>

                    CGPA:
                    <input type="number" step="0.01"
                           name="cgpa" required>

                    City:
                    <input type="text" name="city" required>

                    <button type="submit">Add Student</button>

                </form>

                <h2 class="section">Search Student</h2>

                <form action="/search" method="get">

                    Enter Roll Number:
                    <input type="number" name="rollNo" required>

                    <button type="submit">Search Student</button>

                </form>

                </body>
                </html>
                """);

        return html.toString();
    }

    // Add new student
    @PostMapping("/add")
    public String addStudent(@ModelAttribute Student student) {

        studentService.addStudent(student);

        return "redirect:/";
    }

    // Delete student
    @GetMapping("/delete/{rollNo}")
    public String deleteStudent(@PathVariable int rollNo) {

        studentService.deleteStudent(rollNo);

        return "redirect:/";
    }

    // Search student
    @GetMapping("/search")
    @ResponseBody
    public String searchStudent(@RequestParam int rollNo) {

        Student student =
                studentService.getStudentByRollNo(rollNo);

        if (student == null) {

            return """
                    <h2>Student Not Found!</h2>
                    <a href="/">Go Back</a>
                    """;
        }

        return "<html><body>"
                + "<h1>Student Details</h1>"
                + "<p>Roll Number: " + student.getRollNo() + "</p>"
                + "<p>Name: " + student.getName() + "</p>"
                + "<p>Department: " + student.getDepartment() + "</p>"
                + "<p>Year: " + student.getYear() + "</p>"
                + "<p>CGPA: " + student.getCgpa() + "</p>"
                + "<p>City: " + student.getCity() + "</p>"
                + "<a href='/'>Go Back</a>"
                + "</body></html>";
    }
}
