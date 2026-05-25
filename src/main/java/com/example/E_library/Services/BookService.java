package com.example.E_library.Services;

import com.example.E_library.Model.Author;
import com.example.E_library.Model.Book;
import com.example.E_library.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class BookService {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorService authorService;

    public Long create(Book tobook) {
        Author author=tobook.getAuthor();
        this.authorService.create(author);
        return bookRepository.save(tobook).getId();
    }
}
