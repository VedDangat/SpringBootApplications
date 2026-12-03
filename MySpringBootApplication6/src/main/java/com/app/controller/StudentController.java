package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

import com.app.model.Student;
import com.app.service.StudentServcieInt;

@Controller
public class StudentController {

    @Autowired
    StudentServcieInt ssi;

    // HOME PAGE
    @RequestMapping("/")
    public String home() {
        return "home";
    }

    // OPEN REGISTER PAGE
    @RequestMapping("/openreg")
    public String openRegister() {
        return "register";
    }

    // REGISTER STUDENT
    @RequestMapping(value="/register", method=RequestMethod.POST)
    public String register(@ModelAttribute Student student) {

        ssi.addStudent(student);

        return "success";
    }

    // OPEN LOGIN PAGE
    @RequestMapping("/openlogin")
    public String openLogin() {
        return "login";
    }

    // LOGIN
    @RequestMapping(value="/login", method=RequestMethod.POST)
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        // ADMIN LOGIN
        if (username.equals("admin") && password.equals("admin123")) {
            session.setAttribute("admin", "admin");
            return "redirect:/admin/dashboard";
        }

        // STUDENT LOGIN
        Student student = ssi.loginStudent(username, password);

        if (student != null) {
            session.setAttribute("rollno", student.getRollno());
            return "redirect:/student/dashboard";
        }

        model.addAttribute("error", "Invalid Username or Password");
        return "login";
    }

    // ADMIN DASHBOARD
    @RequestMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/openlogin";
        }

        model.addAttribute("students", ssi.getAllStudents());

        return "successadmin";
    }

    // DELETE STUDENT
    @RequestMapping(value="/admin/delete/{rollno}", method=RequestMethod.POST)
    public String deleteStudent(@PathVariable int rollno,
                                HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/openlogin";
        }

        ssi.deleteStudent(rollno);

        return "redirect:/admin/dashboard";
    }

    // OPEN UPDATE PAGE
    @RequestMapping("/admin/update/{rollno}")
    public String openUpdate(@PathVariable int rollno,
                             HttpSession session,
                             Model model) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/openlogin";
        }

        Student student = ssi.getStudentById(rollno);

        if (student != null) {
            model.addAttribute("student", student);
            return "updatestudent";
        }

        return "redirect:/admin/dashboard";
    }

    // UPDATE STUDENT
    @RequestMapping(value="/admin/update", method=RequestMethod.POST)
    public String update(@ModelAttribute Student student,
                         HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/openlogin";
        }

        ssi.updateStudent(student);

        return "redirect:/admin/dashboard";
    }

    // STUDENT DASHBOARD
    @RequestMapping("/student/dashboard")
    public String studentDashboard(HttpSession session, Model model) {

        Integer rollno = (Integer) session.getAttribute("rollno");

        if (rollno == null) {
            return "redirect:/openlogin";
        }

        Student student = ssi.getStudentById(rollno);

        if (student != null) {
            model.addAttribute("student", student);
            return "successlogin";
        }

        return "redirect:/openlogin";
    }

    // LOGOUT
    @RequestMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }
}
