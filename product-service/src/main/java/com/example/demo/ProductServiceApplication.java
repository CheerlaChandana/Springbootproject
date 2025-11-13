package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
@RestController
@RequestMapping("/api/products")
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return Arrays.asList(
            new Product("p1", "Laptop Pro", 1200.0),
            new Product("p2", "Smart Watch", 150.0)
        );
    }
}

@Data @AllArgsConstructor
class Product {
    private String id;
    private String name;
    private Double price;
}