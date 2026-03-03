package com.barbilling.service;

import com.barbilling.model.Product;
import com.barbilling.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> menuProducts() { return productRepository.findByActiveTrue(); }
    public List<Product> inventoryProducts() { return productRepository.findAll(); }

    public Product addProduct(Product product) {
        if (product.getStockQuantity() < 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "stockQuantity cannot be negative");
        return productRepository.save(product);
    }

    public Product updateStock(String productId, int stockQuantity) {
        Product p = productRepository.findById(productId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        p.setStockQuantity(stockQuantity);
        return productRepository.save(p);
    }
}
