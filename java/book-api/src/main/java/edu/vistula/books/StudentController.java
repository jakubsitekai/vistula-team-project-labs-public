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
    private static final Logger LOGGER = LoggerFactory.getLogger(StudentController.class);

    @GetMapping
    public StudentInfo get() {
        return new StudentInfo(StudentIdentity.LOGIN, 4, "John", "Doe");
    }

    @PostMapping
    public StudentInfo echo(@RequestBody StudentInfo student) {
        LOGGER.info("Info from studentId={} incoming studentId={} firstName={} lastName={}",
                StudentIdentity.LOGIN, student.studentId(), student.firstName(), student.lastName());
        return student;
    }

    public record StudentInfo(String studentId, int groupId, String firstName, String lastName) {}
}
