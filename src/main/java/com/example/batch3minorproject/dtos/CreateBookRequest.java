package com.example.batch3minorproject.dtos;

import com.example.batch3minorproject.models.Author;
import com.example.batch3minorproject.models.Book;
import com.example.batch3minorproject.models.Genre;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateBookRequest {

    @NotBlank
    private String name;

    private Genre genre;

    private String authorName;

    @Email
    @NotBlank
    private String email;

    public Book toBook() {
        return Book.builder()
                .name(name)
                .genre(genre)
                .author(Author.builder()
                        .name(authorName)
                        .email(email)
                        .build())
                .build();
    }
}
