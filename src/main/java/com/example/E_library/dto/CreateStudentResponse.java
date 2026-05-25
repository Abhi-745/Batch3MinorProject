package com.example.E_library.dto;

import com.example.E_library.Model.Gender;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateStudentResponse {

    private long id;
    private String name;
    private Gender gender;
    private String mobile;
    private Integer age;
    private String message;
}
