package com.example.practice_crud_application.controller;

import com.example.practice_crud_application.model.StudentModel;
import com.example.practice_crud_application.service.StudentService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("students/v1")
@AllArgsConstructor
@NoArgsConstructor
public class StudentController {

    @Autowired
    public StudentService studentService;

    // add student
    @PostMapping("/add")
    public ResponseEntity<StudentModel> addStudent(@RequestBody StudentModel studentModel){
        StudentModel addStudent= studentService.addStudent(studentModel);
        return  new ResponseEntity<>(addStudent, HttpStatus.CREATED);
    }

    // get all student
    @GetMapping("/all")
    public ResponseEntity<List<StudentModel>> getAllStudent(){
        List<StudentModel> student = studentService.getAllStudents();
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    // get student by id
    @GetMapping("/{id}")
    public ResponseEntity<StudentModel> getStudentById(@PathVariable Long id){
        Optional<StudentModel> book = studentService.getStudentById(id);
        return book.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // update student
    @PutMapping("/{id}")
    public ResponseEntity<StudentModel> updateStudent(@PathVariable Long id, @RequestBody StudentModel studentModel) {
        try {
            StudentModel updatedStudent = studentService.updateStudent(id, studentModel);
            return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        try {
            studentService.deleteStudent(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }



}
