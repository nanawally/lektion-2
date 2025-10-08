package com.nanawally.javaee.lektion_2.uppgift2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final StudentService studentService; // Interface

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/student")
    public String getStudent(){
        return studentService.getStudentInfo(1L);
    }
}
