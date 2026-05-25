package com.example.batch3minorproject.dtos;

import com.example.batch3minorproject.models.Student;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetStudentResponse {

    Student student;
}
