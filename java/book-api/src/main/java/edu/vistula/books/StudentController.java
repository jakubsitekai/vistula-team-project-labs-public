package edu.vistula.books;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    @GetMapping
    public StudentInfo get() {
        return new StudentInfo(StudentIdentity.LOGIN, 4, "John", "Doe");
    }

    public record StudentInfo(String studentId, int groupId, String firstName, String lastName) {}
}
