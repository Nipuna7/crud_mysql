package com.example.practice_crud_application.service;

import com.example.practice_crud_application.model.StudentModel;
import com.example.practice_crud_application.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    public StudentRepository studentRepository;

    // add student
    public StudentModel addStudent(StudentModel studentModel){
        return studentRepository.save(studentModel);
    }

    // get all student
    public List<StudentModel> getAllStudents(){
        return studentRepository.findAll();
    }

    // get student by id
    public Optional<StudentModel> getStudentById(Long id){
        return studentRepository.findById(id);
    }

    // update student
    public StudentModel updateStudent(Long id,StudentModel studentModel){
        StudentModel student= studentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Student not found with id: "+ id));

        student.setName(studentModel.getName());
        student.setEmail(studentModel.getEmail());

        return studentRepository.save(student);
    }

    // delete student
    public void deleteStudent(Long id){
        StudentModel student= studentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Student not found with id "+ id));

        studentRepository.deleteById(id);
    }
}
