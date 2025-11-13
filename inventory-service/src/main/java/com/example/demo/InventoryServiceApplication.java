package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@SpringBootApplication
@RestController
@RequestMapping("/api/inventory")
public class InventoryServiceApplication {

    private final Map<String, Boolean> stock = new ConcurrentHashMap<>();

    public InventoryServiceApplication() {
        stock.put("p1", true);  // Laptop is in stock
        stock.put("p2", false); // Watch is out of stock
    }

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @GetMapping("/{productId}")
    public boolean isInStock(@PathVariable String productId) {
        return stock.getOrDefault(productId, false);
    }
}