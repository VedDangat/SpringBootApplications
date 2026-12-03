package com.app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.app.model.Student;

@Repository
public interface StudentRepository extends CrudRepository<Student, Integer> {

    Student findByUsernameAndPassword(String username, String password);

}
