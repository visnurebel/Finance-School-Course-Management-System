package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    
    private static List<Map<String, Object>> courses = new ArrayList<>();
    
    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody Map<String, Object> course) {
        course.put("courseId", (long) (courses.size() + 1));
        courses.add(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(course);
    }
    
    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.ok(courses);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {
        if (!courses.isEmpty()) {
            return ResponseEntity.ok(courses.get(0));
        }
        return ResponseEntity.notFound().build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id, @RequestBody Map<String, Object> course) {
        if (!courses.isEmpty()) {
            courses.set(0, course);
        }
        return ResponseEntity.ok(course);
    }
    
    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<?> getCoursesByInstructor(@PathVariable Long instructorId) {
        return ResponseEntity.ok(courses);
    }
    
    @GetMapping("/level/{level}")
    public ResponseEntity<?> getCoursesByLevel(@PathVariable String level) {
        List<Map<String, Object>> filtered = courses.stream()
            .filter(c -> level.equals(c.get("level")))
            .collect(java.util.stream.Collectors.toList());
        
        if (filtered.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No courses found at level: " + level);
        }
        return ResponseEntity.ok(filtered);
    }
}
