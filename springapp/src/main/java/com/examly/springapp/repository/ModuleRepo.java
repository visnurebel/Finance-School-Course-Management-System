package com.examly.springapp.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.Module;

@Repository
public interface ModuleRepo extends JpaRepository<Module, Long> {
}
