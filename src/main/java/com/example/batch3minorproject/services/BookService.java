package com.example.batch3minorproject.services;

import com.example.batch3minorproject.models.Author;
import com.example.batch3minorproject.models.Book;
import com.example.batch3minorproject.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorService  authorService;


    public Long create(Book book) {
        Author author = book.getAuthor();
        this.authorService.create(author);
        return bookRepository.save(book).getId();
    }

    public Book getById(Long id) {
        return this.bookRepository.findById(id).orElse(null);
    }

    public Book saveBook(Book book) {
        return this.bookRepository.save(book);
    }
}
