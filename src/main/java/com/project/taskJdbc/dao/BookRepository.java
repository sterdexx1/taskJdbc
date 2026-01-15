package com.project.taskJdbc.dao;

import com.project.taskJdbc.entity.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {
    List<Book> findAll();
    Optional<Book> getBookById(Integer id);
    void addAndUpdateNewBook(Book book);
    void deleteBook(Integer id);
}
