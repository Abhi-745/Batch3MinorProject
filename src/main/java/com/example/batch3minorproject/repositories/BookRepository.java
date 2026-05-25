package com.example.batch3minorproject.repositories;

import com.example.batch3minorproject.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BookRepository extends JpaRepository<Book, Long> {

}
