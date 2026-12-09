package com.example.inventory.controller;

import com.example.inventory.entity.Product;
import com.example.inventory.service.InventoryService;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@Validated
public class ProductController {

    private final InventoryService inventoryService;

    public ProductController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return inventoryService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return inventoryService.getProductById(id);
    }

    @PostMapping("/{id}/purchase")
    public Product purchaseProduct(
            @PathVariable Long id,
            @RequestParam @Min(value = 1, message = "Quantity must be greater than zero") int quantity) {
        return inventoryService.purchaseProduct(id, quantity);
    }
}
