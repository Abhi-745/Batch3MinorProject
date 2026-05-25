package com.example.batch3minorproject.dtos;

import com.example.batch3minorproject.models.Gender;
import com.example.batch3minorproject.models.Student;
import com.example.batch3minorproject.models.StudentStatus;
import com.example.batch3minorproject.models.User;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateStudentRequest {

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    private String name;

    private Gender gender;

    @NotBlank
    private String mobile;

    private Integer age;

    public Student toStudent() {
        return Student.builder()
                .name(name)
                .gender(gender)
                .mobile(mobile)
                .age(age)
                .status(StudentStatus.ACTIVE)
                .user(User.builder()
                        .username(username)
                        .password(password)
                        .build())
                .build();
    }
}
