package edu.vistula.books;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private static final String PUBLIC_LOGIN = "vistula-team-project-74378";

    @GetMapping
    public StudentInfoDto getStudent() {
        return new StudentInfoDto(PUBLIC_LOGIN, 11, "John", "Doe");
    }
}
