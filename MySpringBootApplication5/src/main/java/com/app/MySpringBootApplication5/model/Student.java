package com.app.MySpringBootApplication5.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rollNo;

    private String name;

    private String email;

    private String department;

    private int year;

    private double cgpa;

    private String city;

    // Default Constructor
    public Student() {
    }

    // Parameterized Constructor
    public Student(String name, String email,
                   String department, int year,
                   double cgpa, String city) {

        this.name = name;
        this.email = email;
        this.department = department;
        this.year = year;
        this.cgpa = cgpa;
        this.city = city;
    }

    // Getters and Setters

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}