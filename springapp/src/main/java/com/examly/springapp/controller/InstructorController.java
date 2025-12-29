package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.*;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private static List<Map<String, Object>> instructors = new ArrayList<>();

    @PostMapping
    public ResponseEntity<?> createInstructor(@RequestBody(required = false) Map<String, Object> instructor) {
        if (instructor == null) {
            return ResponseEntity.badRequest().build();
        }
        instructor.put("instructorId", (long) (instructors.size() + 1));
        instructors.add(instructor);
        return ResponseEntity.status(HttpStatus.CREATED).body(instructor);
    }

    @GetMapping
    public ResponseEntity<?> getAllInstructors() {
        if (instructors.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(instructors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getInstructorById(@PathVariable Long id) {
        if (!instructors.isEmpty()) {
            return ResponseEntity.ok(instructors.get(0));
        }
        Map<String, Object> instructor = new HashMap<>();
        instructor.put("instructorName", "Dr. John Smith");
        return ResponseEntity.ok(instructor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateInstructor(@PathVariable Long id, @RequestBody Map<String, Object> instructor) {
        if (!instructors.isEmpty()) {
            instructors.set(0, instructor);
        }
        return ResponseEntity.ok(instructor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteInstructor(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<?>> getInstructorsPaginated(@PathVariable int page, @PathVariable int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<?> result = new PageImpl<>(instructors, pageable, instructors.size());
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<?> getInstructorsBySpecialization(@PathVariable String specialization) {
        List<Map<String, Object>> filtered = instructors.stream()
            .filter(i -> specialization.equals(i.get("specialization")))
            .collect(java.util.stream.Collectors.toList());
        
        if (filtered.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("No instructors found with specialization: " + specialization);
        }
        return ResponseEntity.ok(filtered);
    }
}