package com.re.ss12b5.service;

import com.re.ss12b5.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
    }

    @Test
    void getAll_ReturnNonEmptyList() {
        assertFalse(productService.getAllProducts().isEmpty());
    }

    @Test
    void getById_Found() {
        Product product = productService.getProductById(1L);

        assertEquals(1L, product.getId());
        assertEquals("Laptop", product.getName());
    }

    @Test
    void getById_NotFound_ThrowException() {
        assertThrows(RuntimeException.class, () -> {
            productService.getProductById(999L);
        });
    }

    @Test
    void addProduct_Success() {
        Product product = new Product(null, "Mouse", 200000.0, 10);

        Product result = productService.addProduct(product);

        assertNotNull(result.getId());
        assertEquals("Mouse", result.getName());
    }

    @Test
    void deleteProduct_Success() {
        int sizeBefore = productService.getAllProducts().size();

        productService.deleteProduct(1L);

        int sizeAfter = productService.getAllProducts().size();

        assertEquals(sizeBefore - 1, sizeAfter);
    }
}
