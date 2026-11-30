
package com.app.MySpringBootApplication1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {

        return """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Student Dashboard</title>

                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            background-color: #f2f4f8;
                            padding: 30px;
                        }

                        h1 {
                            text-align: center;
                            color: #243b64;
                        }

                        p {
                            text-align: center;
                            color: #555;
                        }

                        table {
                            width: 90%;
                            margin: 30px auto;
                            border-collapse: collapse;
                            background-color: white;
                        }

                        th, td {
                            padding: 14px;
                            border: 1px solid #ddd;
                            text-align: center;
                        }

                        th {
                            background-color: #243b64;
                            color: white;
                        }

                        tr:nth-child(even) {
                            background-color: #f2f2f2;
                        }

                        tr:hover {
                            background-color: #e0eaff;
                        }

                        .status {
                            color: green;
                            font-weight: bold;
                        }
                    </style>
                </head>

                <body>

                    <h1>Student Information Dashboard NEW new</h1>

                    <p>Welcome to My Spring Boot Application!</p>

                    <table>
                        <tr>
                            <th>Roll No.</th>
                            <th>Name</th>
                            <th>Department</th>
                            <th>Year</th>
                            <th>CGPA</th>
                            <th>City</th>
                            <th>Status</th>
                        </tr>

                        <tr>
                            <td>52</td>
                            <td>Ved Dangat</td>
                            <td>Computer Science</td>
                            <td>Third Year</td>
                            <td>8.87</td>
                            <td>Pune</td>
                            <td class="status">Active</td>
                        </tr>

                        <tr>
                            <td>53</td>
                            <td>Rahul Sharma</td>
                            <td>Information Technology</td>
                            <td>Third Year</td>
                            <td>8.50</td>
                            <td>Mumbai</td>
                            <td class="status">Active</td>
                        </tr>

                        <tr>
                            <td>54</td>
                            <td>Amit Patil</td>
                            <td>Computer Science</td>
                            <td>Second Year</td>
                            <td>8.20</td>
                            <td>Nashik</td>
                            <td class="status">Active</td>
                        </tr>

                        <tr>
                            <td>55</td>
                            <td>Priya Deshmukh</td>
                            <td>AI & Data Science</td>
                            <td>Third Year</td>
                            <td>9.10</td>
                            <td>Pune</td>
                            <td class="status">Active</td>
                        </tr>

                    </table>

                    <p>Developed using Spring Boot and Java</p>

                </body>
                </html>
                """;
    }
}
