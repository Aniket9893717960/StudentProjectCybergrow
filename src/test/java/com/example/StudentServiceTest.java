package com.example;

import com.example.model.Student;
import com.example.repository.StudentRepository;
import com.example.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;

public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    private StudentService studentService;

    private PasswordEncoder passwordEncoder;

    @Captor
    private ArgumentCaptor<Student> studentArgumentCaptor;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        passwordEncoder = new BCryptPasswordEncoder();
        studentService = new StudentService(studentRepository, passwordEncoder);
    }

    @Test
    public void testSaveStudent() {
        Student student = new Student();
        student.setName("test");
        student.setPassword("password");

        studentService.save(student);

        verify(studentRepository).save(studentArgumentCaptor.capture());
        Student savedStudent = studentArgumentCaptor.getValue();

        assertNotEquals("password", savedStudent.getPassword());
        assertTrue(passwordEncoder.matches("password", savedStudent.getPassword()));
    }
}