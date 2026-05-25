package com.example.E_library.Services;

import com.example.E_library.Model.Student;
import com.example.E_library.Repository.StudentRepository;
import com.example.E_library.dto.CreateStudentRequest;
import com.example.E_library.dto.CreateStudentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public CreateStudentResponse addStudent(CreateStudentRequest dto) {

        Student student = Student.builder()
                .name(dto.getName())
                .gender(dto.getGender())
                .Mobile(dto.getMobile())
                .age(dto.getAge())
                .build();

        Student saved = studentRepository.save(student);

        return CreateStudentResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .gender(saved.getGender())
                .mobile(saved.getMobile())
                .age(saved.getAge())
                .message("Student added successfully!")
                .build();
    }
}
