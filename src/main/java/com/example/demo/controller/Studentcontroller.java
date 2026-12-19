


package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.repository.Studentrepository;

@RestController
public class Studentcontroller {

    private final Studentrepository studentrepository;

    public Studentcontroller(Studentrepository studentrepository) {
        this.studentrepository = studentrepository;
    }

    @GetMapping("/student")
    public List<Student> getStudents() {
        return studentrepository.findAll();
    }
}
