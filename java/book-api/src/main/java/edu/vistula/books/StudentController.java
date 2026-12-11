package edu.vistula.books;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    private static final String OWN_STUDENT_ID = "79726-rida";

    @GetMapping public Student get(){
        return new Student(OWN_STUDENT_ID, 11, "John", "Doe");
    }

    @PostMapping public Student create(@RequestBody Student input){
        log.info("Info from studentId={},studentId={},firstName={},lastName={}",
                OWN_STUDENT_ID, input.studentId(), input.firstName(), input.lastName());
        return input;
    }
}
