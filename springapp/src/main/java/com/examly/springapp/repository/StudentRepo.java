package com.examly.springapp.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Long> {
}
