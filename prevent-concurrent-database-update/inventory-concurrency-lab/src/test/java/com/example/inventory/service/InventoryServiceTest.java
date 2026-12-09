package com.example.inventory.service;

import com.example.inventory.entity.Product;
import com.example.inventory.exception.InsufficientStockException;
import com.example.inventory.exception.InvalidQuantityException;
import com.example.inventory.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private InventoryService inventoryService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product(101L, "Laptop", 10, 0L);
    }

    @Test
    void getsProductById() {
        when(productRepository.findById(101L)).thenReturn(Optional.of(product));

        Product result = inventoryService.getProductById(101L);

        assertEquals(101L, result.getId());
        assertEquals("Laptop", result.getName());
        assertEquals(10, result.getAvailableStock());
    }

    @Test
    void purchasesProductAndReturnsUpdatedProduct() {
        when(productRepository.findById(101L)).thenReturn(Optional.of(product));
        when(productRepository.save(product)).thenReturn(product);

        Product result = inventoryService.purchaseProduct(101L, 2);

        assertEquals(8, result.getAvailableStock());
        verify(productRepository).save(product);
    }

    @Test
    void rejectsPurchaseWhenStockIsInsufficient() {
        when(productRepository.findById(101L)).thenReturn(Optional.of(product));

        assertThrows(InsufficientStockException.class,
                () -> inventoryService.purchaseProduct(101L, 11));

        verifyNoInteractions(productRepository);
    }

    @Test
    void rejectsZeroOrNegativeQuantities() {
        assertThrows(InvalidQuantityException.class,
                () -> inventoryService.purchaseProduct(101L, 0));
        assertThrows(InvalidQuantityException.class,
                () -> inventoryService.purchaseProduct(101L, -1));

        verifyNoInteractions(productRepository);
    }
}
