package com.grocery.controller;

import com.grocery.entity.Student;
import com.grocery.request.StudentRequestDTO;
import com.grocery.response.StudentResponseDTO;
import com.grocery.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody StudentRequestDTO studentRequestDTO) {
        return studentService.saveStudent(studentRequestDTO);
    }
    @PostMapping("/addStudents")
    public List<Student> addStudents(@RequestBody List<Student> students) {
        return studentService.saveStudents(students);
    }

    @GetMapping("/students")
    public List<StudentResponseDTO> students() {
        return studentService.studentList();
    }

    @GetMapping("/student/(id)")
    public Student findStudentById(@PathVariable(name = "id") int id) {
        return studentService.getStudentById(id);
    }

    @PutMapping("/updateStudent")
    public String updateStudent(@RequestBody StudentRequestDTO requestDTO) {
        return studentService.studentUpdate(requestDTO);
    }

    @DeleteMapping("/delete")
    public String deleteStudent(@RequestParam int id) {
        return studentService.deleteStudent(id);

    }
}
