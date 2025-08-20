package com.example.order.controller;

import com.example.order.client.InventoryClient;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class OrderController {

    private final InventoryClient inventoryClient;

    @GetMapping("/api/order")
    public String placeOrder() {
        String response = inventoryClient.checkStock();
        return "📦 Order placed successfully -> " + response;
    }
}
