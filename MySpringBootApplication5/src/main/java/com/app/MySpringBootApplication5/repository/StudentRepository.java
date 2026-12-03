package com.app.MySpringBootApplication5.repository;

import com.app.MySpringBootApplication5.model.Student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository
        extends JpaRepository<Student, Integer> {

}