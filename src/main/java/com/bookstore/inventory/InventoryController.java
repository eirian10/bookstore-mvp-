package com.bookstore.inventory;

import org.salespointframework.inventory.UniqueInventoryItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public String inventory(Model model) {
        model.addAttribute("items", inventoryService.findAllItems());
        return "admin/inventory";
    }

    @PostMapping("/restock/{item}")
    public String restock(@PathVariable UniqueInventoryItem item, @RequestParam int amount) {
        inventoryService.restock(item, amount);
        return "redirect:/admin/inventory";
    }
}