package com.bookstore.inventory;

import com.bookstore.catalog.Book;
import org.salespointframework.inventory.UniqueInventory;
import org.salespointframework.inventory.UniqueInventoryItem;
import org.salespointframework.quantity.Quantity;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final UniqueInventory<UniqueInventoryItem> inventory;

    public InventoryService(UniqueInventory<UniqueInventoryItem> inventory) {
        this.inventory = inventory;
    }

    public Quantity getStock(Book book) {
        return inventory.findByProduct(book)
                .map(UniqueInventoryItem::getQuantity)
                .orElse(Quantity.of(0));
    }

    public Streamable<UniqueInventoryItem> findAllItems() {
        return inventory.findAll();
    }

    public void restock(UniqueInventoryItem item, int amount) {
        if (amount > 0) {
            item.increaseQuantity(Quantity.of(amount));
            inventory.save(item);
        }
    }
}