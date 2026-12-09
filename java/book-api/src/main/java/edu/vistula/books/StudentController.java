package edu.vistula.books;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    // REST 02
    @GetMapping
    public Student get() {
        return new Student(StudentProfile.LOGIN, StudentProfile.GROUP, "John", "Doe");
    }
}