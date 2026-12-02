package com.bookstore.config;

import com.bookstore.catalog.Book;
import com.bookstore.catalog.BookCatalog;
import com.bookstore.user.AuthService;
import org.javamoney.moneta.Money;
import org.salespointframework.core.DataInitializer;
import org.salespointframework.inventory.UniqueInventory;
import org.salespointframework.inventory.UniqueInventoryItem;
import org.salespointframework.quantity.Quantity;
import org.springframework.stereotype.Component;

import static org.salespointframework.core.Currencies.EURO;

@Component
public class DataInitializerConfig implements DataInitializer {

    private final BookCatalog bookCatalog;
    private final UniqueInventory<UniqueInventoryItem> inventory;
    private final AuthService authService;

    public DataInitializerConfig(BookCatalog bookCatalog,
                                 UniqueInventory<UniqueInventoryItem> inventory,
                                 AuthService authService) {
        this.bookCatalog = bookCatalog;
        this.inventory = inventory;
        this.authService = authService;
    }

    @Override
    public void initialize() {
        authService.createAccountIfAbsent("boss", "123", "BOSS");
        authService.createAccountIfAbsent("customer", "123", "CUSTOMER");

        if (bookCatalog.findAll().isEmpty()) {
            bookCatalog.save(new Book("Clean Code", "Robert C. Martin", "978-0132350884", "Technology", Money.of(35.00, EURO)));
            bookCatalog.save(new Book("Domain-Driven Design", "Eric Evans", "978-0321125215", "Technology", Money.of(49.50, EURO)));
            bookCatalog.save(new Book("The Pragmatic Programmer", "Andrew Hunt", "978-0135957059", "Technology", Money.of(42.00, EURO)));
            bookCatalog.save(new Book("Atomic Habits", "James Clear", "978-0735211292", "Self-Help", Money.of(22.00, EURO)));
            bookCatalog.save(new Book("Deep Work", "Cal Newport", "978-1455586691", "Self-Help", Money.of(24.50, EURO)));
            bookCatalog.save(new Book("Sapiens", "Yuval Noah Harari", "978-0062316097", "History", Money.of(28.00, EURO)));

            bookCatalog.findAll().forEach(book ->
                inventory.save(new UniqueInventoryItem(book, Quantity.of(10)))
            );
        }
    }
}