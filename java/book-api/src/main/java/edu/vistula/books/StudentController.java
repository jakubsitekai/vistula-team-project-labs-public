package edu.vistula.books;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    private static final String OWNER_ID = "vistula-team-project-73399";

    @GetMapping
    public StudentDto getStudent() {
        return new StudentDto(OWNER_ID, 5, "John", "Doe");
    }

    @PostMapping
    public StudentDto postStudent(@RequestBody StudentDto incoming) {
        log.info("Info from studentId={} incoming studentId={}, firstName={}, lastName={}",
                OWNER_ID, incoming.studentId(), incoming.firstName(), incoming.lastName());
        return incoming;
    }
}
