package com.app.MySpringBootApplication3.repository;

import com.app.MySpringBootApplication3.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    // Constructor: Add sample records
    public StudentRepositoryImpl() {

        students.add(new Student(52, "Ved Dangat",
                "Computer Science", 3, 8.87, "Pune"));

        students.add(new Student(53, "Rahul Sharma",
                "Information Technology", 3, 8.50, "Mumbai"));

        students.add(new Student(54, "Amit Patil",
                "Computer Science", 2, 8.20, "Nashik"));
    }

    // Add student
    @Override
    public void addStudent(Student student) {

        students.add(student);

        System.out.println("Student Added Successfully!");
        System.out.println("Name: " + student.getName());
        System.out.println("Total Students: " + students.size());
    }

    // Get all students
    @Override
    public List<Student> getAllStudents() {

        return students;
    }

    // Search student
    @Override
    public Student getStudentByRollNo(int rollNo) {

        for (Student student : students) {

            if (student.getRollNo() == rollNo) {
                return student;
            }
        }

        return null;
    }

    // Delete student
    @Override
    public void deleteStudent(int rollNo) {

        Student student = getStudentByRollNo(rollNo);

        if (student != null) {
            students.remove(student);
            System.out.println("Student Deleted Successfully!");
        }
    }
}