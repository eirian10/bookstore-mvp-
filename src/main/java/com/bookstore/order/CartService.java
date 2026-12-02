package com.bookstore.order;

import com.bookstore.catalog.Book;
import org.salespointframework.order.Cart;
import org.salespointframework.quantity.Quantity;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    public void addBook(Cart cart, Book book, int quantity) {
        if (quantity > 0) {
            cart.addOrUpdateItem(book, Quantity.of(quantity));
        }
    }

    public void removeItem(Cart cart, String itemId) {
        cart.removeItem(itemId);
    }
}