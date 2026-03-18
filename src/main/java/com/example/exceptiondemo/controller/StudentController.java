package com.example.exceptiondemo.controller;

import com.example.exceptiondemo.model.Student;
import com.example.exceptiondemo.exception.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id <= 0) {
            throw new InvalidInputException("ID must be greater than 0");
        }

        if (id == 1) {
            return new Student(1, "Pooja");
        } else if (id == 2) {
            return new Student(2, "Rahul");
        }

        throw new StudentNotFoundException("Student not found with ID: " + id);
    }
}