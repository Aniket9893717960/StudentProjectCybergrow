package com.example.service;

import com.example.model.Student;
import com.example.repository.StudentRepository;
import com.example.security.StudentUserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomStudentDetailsService implements UserDetailsService {
    private final StudentRepository studentRepo;

    public CustomStudentDetailsService(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Student user = studentRepo.findByName(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        return new StudentUserDetails(user); // adapter returned
    }
}
