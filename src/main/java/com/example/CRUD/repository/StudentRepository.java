package com.example.CRUD.repository;

import com.example.CRUD.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public interface StudentRepository extends JpaRepository<Student,Long> {

    Optional<Student> findByIdAndDeletedFalse(Long id);


    List<Student> findByAndDeletedFalse();

    boolean existsByEmail(String email);
}
