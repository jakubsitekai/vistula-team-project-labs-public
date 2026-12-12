package edu.vistula.books;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    public record StudentData(String studentId, int groupId, String firstName, String lastName) {}

    @GetMapping
    public StudentData getStudent() {
        return new StudentData("vistula-team-project-72564", 3, "John", "Doe");
    }
}
