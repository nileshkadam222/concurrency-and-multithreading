package com.example.inventory.service;

import com.example.inventory.entity.Product;
import com.example.inventory.exception.InsufficientStockException;
import com.example.inventory.exception.InvalidQuantityException;
import com.example.inventory.exception.ProductNotFoundException;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventoryService {

    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Transactional
    public Product purchaseProduct(Long id, int quantity) {
        if (quantity <= 0) {
            throw new InvalidQuantityException();
        }

        Product product = getProductById(id);
        if (product.getAvailableStock() < quantity) {
            throw new InsufficientStockException(id, quantity, product.getAvailableStock());
        }

        product.setAvailableStock(product.getAvailableStock() - quantity);
        return productRepository.save(product);
    }
}
