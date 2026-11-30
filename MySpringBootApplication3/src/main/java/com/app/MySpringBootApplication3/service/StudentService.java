package com.app.MySpringBootApplication3.service;

import com.app.MySpringBootApplication3.model.Student;
import java.util.List;

public interface StudentService {

    String addStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentByRollNo(int rollNo);

    String deleteStudent(int rollNo);
}