package com.university.student.controller;

import com.university.student.exception.InvalidInputException;
import com.university.student.exception.StudentNotFoundException;
import com.university.student.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class StudentController {

    private static final Map<Integer, Student> students = Map.of(
        1, new Student(1, "Alice", "Computer Science"),
        2, new Student(2, "Bob", "Mathematics"),
        3, new Student(3, "Carol", "Physics")
    );

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable String id) {
        int studentId;
        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid ID format: '" + id + "'. ID must be a numeric value.");
        }

        Student student = students.get(studentId);
        if (student == null) {
            throw new StudentNotFoundException(studentId);
        }
        return student;
    }
}
