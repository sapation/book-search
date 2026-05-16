package com.webtech.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import com.webtech.entity.Book;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class BookServiceTest {

    @Autowired
    private BookService bookService;

    @Test
    void testSearchBooksWhenTermIsEmpty() {
        String searchTerm = "";
        assertThrows(IllegalArgumentException.class, () -> 
        bookService.searchBooks(searchTerm));
    }

    @Test
    void testSearchBooksTermIsNull() {
        String searchTerm = null;
        assertThrows(IllegalArgumentException.class, () -> 
        bookService.searchBooks(searchTerm));
    }

    @Test
    void testSearchBooksTermIsValid() {
        String searchTerm = "algorithms";
        List<Book> books = bookService.searchBooks(searchTerm);
        assertTrue(books.size() > 0);
    }
}
