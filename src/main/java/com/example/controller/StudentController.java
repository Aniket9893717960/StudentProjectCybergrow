package com.example.controller;

import com.example.exception.StudentNotFound;
import com.example.model.Student;
import com.example.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/students") // All URLs in this controller will start with /students
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * Handles GET requests to /students. Displays a paginated list of all students.
     * Can also display details for a single student if a 'viewId' is provided.
     */

//    @GetMapping("/hello")
//    public String hello(Model model) {
//        model.addAttribute("newStudent",new Student());
//        return "student";
//    }

//    @GetMapping("/security")
//    public String SecurityHello(Model model)

    @GetMapping("/sort")
    public String listStudents(Model model,
                               @RequestParam(name = "page", defaultValue = "1") int pageNo,
                               @RequestParam(name = "size", defaultValue = "5") int pageSize,
                               @RequestParam(name = "sortField", defaultValue = "age") String sortField,
                               @RequestParam(name = "sortDir", defaultValue = "asc") String sortDir,
                               @RequestParam(name = "viewId", required = false) Long viewId) {

        // Pageable is zero-based, so subtract 1 from pageNo
        Pageable pageable = PageRequest.of(pageNo - 1, pageSize,
                sortDir.equalsIgnoreCase("asc") ? Sort.by(sortField).ascending() : Sort.by(sortField).descending());

        Page<Student> studentPage = studentService.SearchByfindPaginated(pageable);

        model.addAttribute("students", studentPage.getContent());
        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", studentPage.getTotalPages());
        model.addAttribute("size", pageSize);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");

        model.addAttribute("newStudent", new Student()); // For the "Add" form

        // If a viewId is present, fetch that student and add to the model
        if (viewId != null) {
            studentService.findById(viewId)
                    .ifPresent(selected -> model.addAttribute("selectedStudent", selected));
        }

        return "student"; // Renders student.html
    }


    /**
     * Handles POST requests to /students/add.
     * Saves the new student from the form to the database.
     */
    @PostMapping("/add")
    public String addStudent(@ModelAttribute Student student,@RequestParam("file") MultipartFile file) throws Exception  {
        if (!file.isEmpty()) {
            student.setImage(file.getBytes());
        }
        studentService.save(student);
        return "redirect:/students/sort"; // Redirects to the main list page
    }

    /**
     * Handles POST requests to /students/delete/{id}.
     * Deletes a student by their ID.
     */
    @PostMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        // Check if student exists before deleting to be safe
        Student student = studentService.findById(id)
                .orElseThrow(() -> new StudentNotFound("Student not found with ID: " + id));
        studentService.deleteById(student.getId());
        return "redirect:/students/sort"; // Redirects to the main list page
    }

    /**
     * Handles GET requests to /students/edit/{id}.
     * Fetches the student to be edited and displays the update form.
     */
    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        // Find the student by ID or return to the list if not found
        Student student = studentService.findById(id)
                .orElseThrow(() -> new StudentNotFound("Invalid student Id:" + id));
        model.addAttribute("student", student);
        return "update"; // Renders update.html
    }

    /**
     * Handles POST requests to /students/update/{id}.
     * Processes the form submission and updates the student in the database.
     */
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id, @ModelAttribute Student student,  @RequestParam("file") MultipartFile file) throws Exception {
        // Ensure the ID from the path is set on the student object before saving
        student.setId(id);
        if (!file.isEmpty()) {
            student.setImage(file.getBytes());
        } else {
            // keep old image if none uploaded
            studentService.findById(id).ifPresent(old -> student.setImage(old.getImage()));
        }
        studentService.save(student);
        return "redirect:/students/sort"; // Redirects to the main list page
    }

    @GetMapping("/image/{id}")
    public ResponseEntity<byte[]> getStudentImage(@PathVariable Long id) {
        return studentService.findById(id)
                .filter(stu -> stu.getImage() != null)
                .map(stu -> ResponseEntity.ok()
                        .contentType(MediaType.IMAGE_JPEG)
                        .body(stu.getImage()))
                .orElse(ResponseEntity.notFound().build());
    }
}