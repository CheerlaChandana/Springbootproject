package com.example.demo;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final InventoryClient inventoryClient;
    private final NotificationClient notificationClient;

    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody OrderRequest request) {
        boolean inStock = inventoryClient.isInStock(request.getProductId());

        if (inStock) {
            notificationClient.sendNotification(request);
            return ResponseEntity.ok("Order Placed!");
        } else {
            return ResponseEntity.badRequest().body("Out of Stock");
        }
    }
}

@Data
class OrderRequest { private String productId; }