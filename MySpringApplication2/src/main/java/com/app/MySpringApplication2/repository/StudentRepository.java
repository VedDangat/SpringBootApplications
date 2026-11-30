package com.app.MySpringApplication2.repository;

import com.app.MySpringApplication2.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    private final List<Student> students = new ArrayList<>();

    // Constructor: Add sample students
    public StudentRepository() {

        students.add(new Student(
                52, "Ved Dangat", "Computer Science",
                3, 8.87, "Pune"
        ));

        students.add(new Student(
                53, "Rahul Sharma", "Information Technology",
                3, 8.50, "Mumbai"
        ));

        students.add(new Student(
                54, "Amit Patil", "Computer Science",
                2, 8.20, "Nashik"
        ));
    }

    // Get all students
    public List<Student> getAllStudents() {
        return students;
    }

    // Add student
    public void addStudent(Student student) {
        students.add(student);
    }

    // Find student by roll number
    public Student getStudentByRollNo(int rollNo) {

        for (Student student : students) {

            if (student.getRollNo() == rollNo) {
                return student;
            }
        }

        return null;
    }

    // Delete student
    public boolean deleteStudent(int rollNo) {

        return students.removeIf(
                student -> student.getRollNo() == rollNo
        );
    }
}
