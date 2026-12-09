package edu.vistula.books;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    private static final Logger log =
            LoggerFactory.getLogger(StudentController.class);

    @GetMapping("/api/student")
    public StudentInfo getStudent() {
        return new StudentInfo(
                "Victoria73927",
                5,
                "John",
                "Doe"
        );
    }

    @PostMapping("/api/student")
    public StudentInfo postStudent(@RequestBody StudentInfo studentInfo) {

        log.info(
            "Info from studentId=Victoria73927 incoming studentId={} firstName={} lastName={}",
            studentInfo.studentId(),
            studentInfo.firstName(),
            studentInfo.lastName()
        );

        return studentInfo;
    }
}