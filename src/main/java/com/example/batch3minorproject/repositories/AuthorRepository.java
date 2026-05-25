package com.example.batch3minorproject.repositories;

import com.example.batch3minorproject.models.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
