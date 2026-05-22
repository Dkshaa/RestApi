package org.diksha.controller;

import lombok.RequiredArgsConstructor;
import org.diksha.entity.Student;
import org.diksha.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student)
    {
        return new ResponseEntity<>(studentService.saveStudent(student),HttpStatus.CREATED);
    }

    @GetMapping("/getall")
    public ResponseEntity<?> fetchAllStudents()
    {
        List<Student> allStu= studentService.getAllStudents();

        return new ResponseEntity<>(allStu,HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> modifyStudent(@PathVariable int id,@RequestBody Student student)
    {
        Student updateStudent = studentService.updateStudent(id,student);
        return new ResponseEntity<>(updateStudent,HttpStatus.OK);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id)
    {
        String message = studentService.softDeleteStudent(id);
        return new ResponseEntity<>(message,HttpStatus.OK);

    }
}
