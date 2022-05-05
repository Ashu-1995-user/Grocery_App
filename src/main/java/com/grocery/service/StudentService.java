package com.grocery.service;

import com.grocery.entity.Student;
import com.grocery.repository.StudentRepository;
import com.grocery.request.StudentRequestDTO;
import com.grocery.response.StudentResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;


    //GET
    public Student getStudentById(int id) {
        /*return studentRepository.getById(id);*/
        return null;
    }

    //Get List
    public List<StudentResponseDTO> studentList() {
        /*List<Student> students = studentRepository.findAll();
        List<StudentResponseDTO> studentResponseDTOS = new ArrayList<>();
        students.forEach(student -> {
            StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
            studentResponseDTO.setId(student.getId());
            studentResponseDTO.setName(student.getName());
            if (student.getMarks() >= 1000) {
                studentResponseDTO.setGrade("First Class");
            } else {
                studentResponseDTO.setGrade("Second Class");
            }
            studentResponseDTOS.add(studentResponseDTO);
        });
        return studentResponseDTOS;*/
        return  null;
    }

    //post
    public Student saveStudent(StudentRequestDTO requestDTO) {
        /*Student student = new Student();
        student.setName(requestDTO.getName());
        return studentRepository.save(student);*/
        return null;
    }

    //post List
    public List<Student> saveStudents(List<Student> students) {
        /*return studentRepository.saveAll(students);*/
        return null;
    }

    // update - put
    public String studentUpdate(StudentRequestDTO requestDTO) {
        /*studentRepository.findById(requestDTO.getId()).ifPresentOrElse(student -> {
            student.setName(requestDTO.getName());
            studentRepository.save(student);
        }, () -> {
            System.out.println("Record not found");
        });*/

        return "Student Record Updated";
    }

    //delete
    public String deleteStudent(int id) {
        /*Student student = new Student();
        studentRepository.findById(id).ifPresentOrElse(student1 -> {
            studentRepository.delete(student);
        }, () -> {
            throw new RuntimeException();
        });*/
        return "Student record deleted successfully";
    }
}
