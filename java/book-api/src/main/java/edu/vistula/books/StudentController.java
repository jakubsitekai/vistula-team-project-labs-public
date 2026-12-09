package edu.vistula.books;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    private static final String PUBLIC_LOGIN = "vistula-team-project-74378";

    @GetMapping
    public StudentInfoDto getStudent() {
        return new StudentInfoDto(PUBLIC_LOGIN, 11, "John", "Doe");
    }

    @PostMapping
    public StudentInfoDto submitStudent(@RequestBody StudentInfoDto incoming) {
        log.info(
                "Info from studentId={}, incomingStudentId={}, firstName={}, lastName={}",
                PUBLIC_LOGIN,
                incoming.studentId(),
                incoming.firstName(),
                incoming.lastName()
        );
        return incoming;
    }
}
