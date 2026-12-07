package edu.vistula.books;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @GetMapping
    public Student get() {
        return new Student(Me.LOGIN, Me.GROUP, "John", "Doe");
    }
}
