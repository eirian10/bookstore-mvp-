package com.bookstore.catalog;

import jakarta.persistence.Entity;
import org.javamoney.moneta.Money;
import org.salespointframework.catalog.Product;

@Entity
public class Book extends Product {

    private String author;
    private String isbn;
    private String genre;

    @SuppressWarnings("unused")
    private Book() {}

    public Book(String name, String author, String isbn, String genre, Money price) {
        super(name, price);
        this.author = author;
        this.isbn = isbn;
        this.genre = genre;
    }

    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public String getGenre() { return genre; }
}