package com.example.service;

import com.example.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface StudentServiceImpl {
    Page<Student> SearchByfindPaginated(Pageable pageable);
    Optional<Student> findById(Long id);
}
