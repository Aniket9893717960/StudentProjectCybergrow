package com.example.controller;

import com.example.model.Student;
import com.example.model.StudentPageResponse;
import com.example.service.StudentService;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Objects;

@RestController
@RequestMapping("/students") // All URLs in this controller will start with /students
public class StudentRestController {
    public final StudentService service;

    public StudentRestController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/sortByREST")
    public StudentPageResponse listStudents(
            @RequestParam(name = "page", defaultValue = "1") int pageNo,
            @RequestParam(name = "size", defaultValue = "5") int pageSize,
            @RequestParam(name = "sortField", defaultValue = "age") String sortField,
            @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir,
            @RequestParam(name = "viewId", required = false) Long viewId) {
        Pageable pageable = PageRequest.of(pageNo -1,
                pageSize, sortDir.equalsIgnoreCase("asc") ? Sort.by(sortField).ascending() : Sort.by(sortField).descending());

        Page<Student> studentPage = service.SearchByfindPaginated(pageable);
        // If viewId is passed, just return that single student
        if (viewId!=null){
            new PageImpl<>(Objects.requireNonNull(service.findById(viewId)
                    .map(Collections::singletonList)
                    .orElse(Collections.EMPTY_LIST)),pageable,1);
        }else {
            studentPage = service.SearchByfindPaginated(pageable);
        }
        // Build response DTO
        return new StudentPageResponse(
                studentPage.getContent(),
                studentPage.getNumber() + 1,  // current page (1-based)
                studentPage.getTotalPages(),
                studentPage.getTotalElements(),
                studentPage.getSize(),
                sortField,
                sortDir
        );
    }

//    @PostMapping("/login")
//    public String login(@RequestParam String username, @RequestParam String password){
//        if("moHit".equals(username) && "1234".equals(password)){
//            return jwtUtil.generatetoken(username);
//        }
//        throw new RuntimeException("Invalied credentials");
//    }
}