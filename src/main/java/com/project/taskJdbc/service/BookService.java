package com.project.taskJdbc.service;

import com.project.taskJdbc.entity.Book;
import com.project.taskJdbc.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Transactional
    public List<Book> getAllBooks() {
        return (List<Book>) bookRepository.findAll();
    }

    @Transactional
    public Optional<Book> getBookById(Integer id) {
        return bookRepository.findById(id);
    }

    @Transactional
    public void addNewBook(Book book) {
        bookRepository.save(book);
    }

    @Transactional
    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }

    @Transactional
    public void updateBook(Book book) {
        bookRepository.save(book);
    }
}
