package com.example.batch3minorproject.controllers;

import com.example.batch3minorproject.dtos.CreateStudentRequest;
import com.example.batch3minorproject.dtos.GetStudentResponse;
import com.example.batch3minorproject.dtos.UpdateStudentRequest;
import com.example.batch3minorproject.models.Student;
import com.example.batch3minorproject.models.User;
import com.example.batch3minorproject.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/add") // /user/signup
    public Long addStudent(@RequestBody CreateStudentRequest createStudentRequest) {
        return this.studentService.createStudent(createStudentRequest.toStudent());
    }

    @GetMapping("/admin/get")
    public GetStudentResponse getStudentByAdmin(@RequestParam("id") Long id) {
        return this.studentService.getStudent(id);
    }

    @GetMapping("/get")
    public GetStudentResponse getStudent() {

        SecurityContext securityContext = SecurityContextHolder.getContext();
        Authentication authentication = securityContext.getAuthentication();
        User user = (User)authentication.getPrincipal();
        Long id = user.getStudent().getId();

        return this.studentService.getStudent(id);
    }

    @PatchMapping("/patch")
    public GetStudentResponse updateStudent(@RequestBody UpdateStudentRequest updateStudentRequest) {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        Authentication authentication = securityContext.getAuthentication();
        User user = (User)authentication.getPrincipal();
        Long id = user.getStudent().getId();
        return this.studentService.updateStudent(updateStudentRequest.toStudent(),id);
    }

    @DeleteMapping("/deactivate")
    public void deleteStudent() {
        SecurityContext securityContext = SecurityContextHolder.getContext();
        Authentication authentication = securityContext.getAuthentication();
        User user = (User)authentication.getPrincipal();
        Long id = user.getStudent().getId();
        this.studentService.deactivate(id);
    }
}
