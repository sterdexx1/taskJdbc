package com.project.taskJdbc.dao;

import com.project.taskJdbc.entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BookRepositoryImpl implements BookRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public BookRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private RowMapper<Book> bookRowMapper = (rs, rowNum) -> {
        Book book = new Book();
        book.setId(rs.getInt("id"));
        book.setTitle(rs.getString("title"));
        book.setAuthor(rs.getString("author"));
        book.setPublicationYear(rs.getInt("publication_year"));
        return book;
    };

    @Override
    public List<Book> findAll() {
        return jdbcTemplate.query("SELECT * FROM book", bookRowMapper);
    }

    @Override
    public Optional<Book> getBookById(Integer id) {
        return Optional.ofNullable(jdbcTemplate.queryForObject("SELECT * FROM book WHERE id = ?",
                new Object[]{id}, bookRowMapper));
    }

    @Override
    public void addAndUpdateNewBook(Book book) {
        if (book.getId() == null) {
            jdbcTemplate.update(
                    "INSERT INTO book (title, author, publication_year) VALUES (?, ?, ?)",
                    book.getTitle(), book.getAuthor(), book.getPublicationYear()
            );
            Integer generatedId = jdbcTemplate.queryForObject(
                    "SELECT LAST_INSERT_ID()", Integer.class
            );
            book.setId(generatedId);
        } else {
            jdbcTemplate.update(
                    "UPDATE book SET title = ?, author = ?, publication_year = ? WHERE id = ?",
                    book.getTitle(), book.getAuthor(), book.getPublicationYear(), book.getId()
            );
        }
    }

    @Override
    public void deleteBook(Integer id) {
        jdbcTemplate.update("DELETE FROM book WHERE id = ?", id);
    }

}
