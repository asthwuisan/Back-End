package com.backend.demo.service;

import com.backend.demo.dto.BookDto;
import com.backend.demo.model.Book;
import com.backend.demo.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService{

    private final BookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();// select * from book
    }

    @Override
    public Book createBook(BookDto bookDto) {
        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setIsbn(bookDto.getIsbn());
        book.setAuthor(bookDto.getAuthor());

        return bookRepository.save(book);
    }

    @Override
    public Book getDetail(Long id) {
        Optional<Book> book = bookRepository.findById(id);
        return book.get();
    }

    @Override
    public Book updateBook(Long id, BookDto bookDto) {
        Optional<Book> bookOpt = bookRepository.findById(id); // where id = id
        if(bookOpt.isPresent()){
            Book book = bookOpt.get();
            book.setAuthor(bookDto.getAuthor());
            book.setIsbn(bookDto.getIsbn());
            book.setTitle(bookDto.getTitle());
            book.setId(id);
            return bookRepository.save(book);
        }
        return null;
    }

    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteById(id); // delete where id = id
    }
}
