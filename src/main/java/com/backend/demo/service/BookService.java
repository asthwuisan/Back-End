package com.backend.demo.service;

import com.backend.demo.dto.BookDto;
import com.backend.demo.model.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    Book createBook(BookDto bookDto);
    Book getDetail(Long id);
    Book updateBook(Long id, BookDto bookDto);
    void deleteBook(Long id);
}
