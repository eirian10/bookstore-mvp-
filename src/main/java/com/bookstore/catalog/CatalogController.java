package com.bookstore.catalog;

import com.bookstore.inventory.InventoryService;
import org.salespointframework.quantity.Quantity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.Map;

@Controller
public class CatalogController {

    private final BookService bookService;
    private final InventoryService inventoryService;

    public CatalogController(BookService bookService, InventoryService inventoryService) {
        this.bookService = bookService;
        this.inventoryService = inventoryService;
    }

    @GetMapping({"/", "/books"})
    public String catalog(@RequestParam(required = false, defaultValue = "ALL") String genre, Model model) {
        var books = bookService.findBooks(genre);
        Map<Book, Quantity> stockMap = new HashMap<>();
        books.forEach(book -> stockMap.put(book, inventoryService.getStock(book)));

        model.addAttribute("books", books);
        model.addAttribute("stockMap", stockMap);
        model.addAttribute("selectedGenre", genre);
        return "catalog";
    }
}