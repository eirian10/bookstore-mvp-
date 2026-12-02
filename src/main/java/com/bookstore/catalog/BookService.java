package com.bookstore.catalog;

import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookCatalog bookCatalog;

    public BookService(BookCatalog bookCatalog) {
        this.bookCatalog = bookCatalog;
    }

    public Streamable<Book> findBooks(String genre) {
        if (genre == null || genre.isBlank() || genre.equalsIgnoreCase("ALL")) {
            return bookCatalog.findAll();
        }
        return bookCatalog.findByGenre(genre);
    }
}