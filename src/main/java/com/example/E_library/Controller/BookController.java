package com.example.E_library.Controller;

import com.example.E_library.Services.BookService;
import com.example.E_library.dto.CreateBookRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Book")
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping("/add")
    public Long createBook(@Valid @RequestBody CreateBookRequest createBookRequest){

        return this.bookService.create(createBookRequest.tobook());

    }

}
