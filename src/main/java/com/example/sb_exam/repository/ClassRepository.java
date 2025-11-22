// src/main/java/com/example/sb_exam/repository/ClassRepository.java
package com.example.sb_exam.repository;

import com.example.sb_exam.entity.Clazz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassRepository extends JpaRepository<Clazz, Long> {
}