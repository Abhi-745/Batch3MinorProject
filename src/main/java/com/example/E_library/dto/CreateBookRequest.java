package com.example.E_library.dto;

import com.example.E_library.Model.Author;
import com.example.E_library.Model.Book;
import com.example.E_library.Model.Genre;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CreateBookRequest {
    private String name;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    private String authorName;

    private String email;

    public Book tobook(){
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
