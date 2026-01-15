package com.project.taskJdbc.controller;

import com.project.taskJdbc.entity.Book;
import com.project.taskJdbc.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ControllerApp {

    private final BookService bookService;

    @Autowired
    public ControllerApp(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks(){
        return new ResponseEntity<>(bookService.getAllBooks(), HttpStatus.OK);
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Optional<Book>> getBookById(@PathVariable Integer id){
        return new ResponseEntity<>(bookService.getBookById(id), HttpStatus.OK);
    }

    @PostMapping("/books")
    public ResponseEntity<String> addNewBook(@RequestBody Book book){
        bookService.addNewBook(book);
        return new ResponseEntity<>("New book added",HttpStatus.OK);
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Integer id){
        bookService.deleteBook(id);
        return new ResponseEntity<>("Book is deleted",HttpStatus.OK);
    }

    @PutMapping("/books")
    public ResponseEntity<String> updateBook(@RequestBody Book book){
        bookService.updateBook(book);
        return new ResponseEntity<>("Book is updated",HttpStatus.OK);
    }
}
