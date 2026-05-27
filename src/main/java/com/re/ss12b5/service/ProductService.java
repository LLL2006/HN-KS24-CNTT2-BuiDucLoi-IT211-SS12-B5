package com.re.ss12b5.service;


import com.re.ss12b5.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();
    private Long currentId = 1L;

    public ProductService() {
        products.add(new Product(currentId++, "Laptop", 15000000.0, 5));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm có id = " + id));
    }

    public Product addProduct(Product product) {
        product.setId(currentId++);
        products.add(product);
        return product;
    }

    public Product updateProduct(Long id, Product productUpdate) {
        Product product = getProductById(id);

        product.setName(productUpdate.getName());
        product.setPrice(productUpdate.getPrice());
        product.setQuantity(productUpdate.getQuantity());

        return product;
    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        products.remove(product);
    }
}