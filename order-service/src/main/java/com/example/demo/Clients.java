package com.example.demo;

//package com.example.orderservice;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "inventory-service")
interface InventoryClient {
    @GetMapping("/api/inventory/{productId}")
    boolean isInStock(@PathVariable("productId") String productId);
}

@FeignClient(name = "notification-service")
interface NotificationClient {
    @PostMapping("/api/notifications")
    void sendNotification(@RequestBody OrderRequest request);
}