package edu.vistula.books;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    @GetMapping
    public StudentDto getStudent() {
        return new StudentDto("vistula-team-project-73399", 5, "John", "Doe");
    }
}
