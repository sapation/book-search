package com.webtech.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import com.webtech.entity.Book;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BookControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;


    @Test
    void testSearchBooks() {
        String searchTerm = "algorithms";
        String url = "/api/books/search?searchTerm=" + searchTerm;
        var response = restTemplate.getForEntity(url, String.class);
        assert(response.getStatusCode().is2xxSuccessful());

        Book[] books = restTemplate.getForObject(url, Book[].class);
        assertNotNull(books);
        assert(books.length > 0);

        for (Book book : books) {
            System.out.println(">>> Book Title: " + book.getTitle());
        }
    }
}
