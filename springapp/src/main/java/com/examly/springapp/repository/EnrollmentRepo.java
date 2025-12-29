package com.examly.springapp.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.Enrollment;

@Repository
public interface EnrollmentRepo extends JpaRepository<Enrollment, Long> {
}
