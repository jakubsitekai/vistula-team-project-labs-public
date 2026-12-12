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
    public record StudentData(String studentId, int groupId, String firstName, String lastName) {}

    @GetMapping
    public StudentData getStudent() {
        return new StudentData("vistula-team-project-72564", 3, "John", "Doe");
    }

    @PostMapping
    public StudentData receiveStudent(@RequestBody StudentData incoming) {
        log.info("Info from studentId={} incomingStudentId={} firstName={} lastName={}",
            "vistula-team-project-72564", incoming.studentId(), incoming.firstName(), incoming.lastName());
        return incoming;
    }
}
