package com.example1.student_management.service;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example1.student_management.entity.Student;
import com.example1.student_management.repository.StudentRepository;

@Slf4j
@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student saveStudent(Student student){
        Student existing = repo.findByEmail(student.getEmail());

        if(existing != null){
            log.info("Student with email {} already exists", student.getEmail());
            throw new RuntimeException("Student already exists with this email");
        }
        return repo.save(student);
    }

    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    public Student getStudentById(Long id){
        return repo.findById(id).orElse(null);
    }

    public void deleteStudent(Long id){
        repo.deleteById(id);
    }


    }
