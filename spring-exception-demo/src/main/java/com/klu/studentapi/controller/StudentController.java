package com.klu.studentapi.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.studentapi.model.Student;
import com.klu.studentapi.exception.StudentNotFoundException;
import com.klu.studentapi.exception.InvalidInputException;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id <= 0) {
            throw new InvalidInputException("Invalid Student ID");
        }

        if (id != 1) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }

        return new Student(1, "Keerthana", "CSE");
    }
}