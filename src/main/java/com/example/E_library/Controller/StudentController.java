package com.example.E_library.Controller;

import com.example.E_library.Services.StudentService;
import com.example.E_library.dto.CreateStudentRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Student")

public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/add")
    public Long addStudent(@Valid @RequestBody CreateStudentRequest createStudentRequest) {
        return this.studentService.createStudent(CreateStudentRequest.toStudent());
    }

    @GetMapping("/get")
    public GetStudentResponse getStudent(@RequestParam("id") Long id) {
        return this.studentService.getStudent(id);
    }

    @PatchMapping("/patch")
    public GetStudentResponse updateStudent(
            @RequestBody UpdateStudentRequest updateStudentRequest,
            @RequestParam("id") Long id
    ) {
        return this.studentService.updateStudent(updateStudentRequest.toStudent(), id);
    }

    @DeleteMapping("/deactivate")
    public void deleteStudent(@RequestParam("id") Long id) {
        this.studentService.deactivate(id);
    }
}

