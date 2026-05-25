package com.example.E_library.Services;

import com.example.E_library.Model.Author;
import com.example.E_library.Repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class AuthorService {
    @Autowired
    private AuthorRepository authorRepository;
    public Author create(Author author){
        return authorRepository.save(author);
    }

}
