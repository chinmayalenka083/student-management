package com.example1.student_management.controller;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example1.student_management.entity.Student;
import com.example1.student_management.service.StudentService;

@RestController
@Slf4j
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public Student addStudent(@RequestBody Student student){
        return service.saveStudent(student);
    }

    @GetMapping
    public List<Student> getStudents(){
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id){
        log.info("Getting student with id {}", id);
        return service.getStudentById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id){
        log.info("Deleting student with id {}", id);
        service.deleteStudent(id);
        log.info("Successfully deleted student with id {}", id);
        return "Student Deleted";
    }

}
