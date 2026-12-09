package edu.vistula.books;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    // REST 02
    @GetMapping
    public Student get() {
        return new Student(StudentProfile.LOGIN, StudentProfile.GROUP, "John", "Doe");
    }

    // REST 03: the first id is always MY login, never the one from the request
    @PostMapping
    public Student post(@RequestBody Student incoming) {
        log.info("Info from studentId={} received: studentId={}, firstName={}, lastName={}",
                StudentProfile.LOGIN, incoming.studentId(), incoming.firstName(), incoming.lastName());
        return incoming;
    }
}