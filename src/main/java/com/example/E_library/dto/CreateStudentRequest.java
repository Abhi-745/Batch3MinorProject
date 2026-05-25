package com.example.E_library.dto;

import com.example.E_library.Model.Gender;
import com.example.E_library.Model.Student;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateStudentRequest {

    private String name;
    private Gender gender;
    private String mobile;
    private Integer age;
    public Student toStudent(){
        return Student
                .builder()
                .name(name)
                .gender(gender)
                .Mobile(mobile)
                .age(age)
                .status(StudentStatus.ACTIVE)
                .build();

    }
}
