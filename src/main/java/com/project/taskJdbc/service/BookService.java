package com.project.taskJdbc.service;


import com.project.taskJdbc.dao.BookRepositoryImpl;
import com.project.taskJdbc.entity.Book;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepositoryImpl bookRepository;

    public BookService(BookRepositoryImpl bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Integer id) {
        return bookRepository.getBookById(id);
    }

    @Transactional
    public void addNewBook(Book book) {
        bookRepository.addAndUpdateNewBook(book);
    }

    @Transactional
    public void deleteBook(Integer id) {
        bookRepository.deleteBook(id);
    }

    @Transactional
    public void updateBook(Book book) {
        bookRepository.addAndUpdateNewBook(book);
    }
}
