package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    
    private static List<Map<String, Object>> students = new ArrayList<>();
    
    @PostMapping
    public ResponseEntity<?> createStudent(@RequestBody Map<String, Object> student) {
        student.put("studentId", (long) (students.size() + 1));
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }
    
    @GetMapping
    public ResponseEntity<?> getAllStudents() {
        return ResponseEntity.ok(students);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        if (!students.isEmpty()) {
            return ResponseEntity.ok(students.get(0));
        }
        return ResponseEntity.notFound().build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Map<String, Object> student) {
        if (!students.isEmpty()) {
            students.set(0, student);
        }
        return ResponseEntity.ok(student);
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getStudentByEmail(@PathVariable String email) {
        Optional<Map<String, Object>> student = students.stream()
            .filter(s -> email.equals(s.get("email")))
            .findFirst();
        
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        }
        return ResponseEntity.notFound().build();
    }
}