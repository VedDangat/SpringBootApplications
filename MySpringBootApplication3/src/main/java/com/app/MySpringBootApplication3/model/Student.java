package com.app.MySpringBootApplication3.model;

public class Student {

    private int rollNo;
    private String name;
    private String department;
    private int year;
    private double cgpa;
    private String city;

    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(int rollNo, String name, String department,
                   int year, double cgpa, String city) {

        this.rollNo = rollNo;
        this.name = name;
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
