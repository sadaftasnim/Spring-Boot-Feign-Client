package com.example.inventory.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventoryController {

    @GetMapping("/api/inventory")
    public String checkStock() {
        return "✅ Product is in stock";
    }
}
