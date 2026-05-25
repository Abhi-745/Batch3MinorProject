package com.example.batch3minorproject.dtos;

import com.example.batch3minorproject.models.Gender;
import com.example.batch3minorproject.models.Student;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateStudentRequest {

    private String name;

    private Gender gender;

    private String mobile;

    private Integer age;

    public Student toStudent() {
        return Student.builder()
                .name(name)
                .gender(gender)
                .mobile(mobile)
                .age(age)
                .build();
    }
}
