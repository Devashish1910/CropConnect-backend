package com.barbilling.controller;

import com.barbilling.model.Product;
import com.barbilling.model.UserRole;
import com.barbilling.service.ProductService;
import com.barbilling.service.RoleGuardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;
    private final RoleGuardService roleGuardService;

    public ProductController(ProductService productService, RoleGuardService roleGuardService) {
        this.productService = productService;
        this.roleGuardService = roleGuardService;
    }

    @GetMapping("/menu")
    public List<Product> menu(@RequestHeader("X-USER-ROLE") String role) {
        roleGuardService.requireRole(role, UserRole.WAITER, UserRole.MANAGER, UserRole.ADMIN);
        return productService.menuProducts();
    }

    @GetMapping("/inventory")
    public List<Product> inventory(@RequestHeader("X-USER-ROLE") String role) {
        roleGuardService.requireRole(role, UserRole.MANAGER, UserRole.ADMIN);
        return productService.inventoryProducts();
    }

    @PostMapping
    public Product add(@RequestHeader("X-USER-ROLE") String role, @RequestBody Product product) {
        roleGuardService.requireRole(role, UserRole.MANAGER, UserRole.ADMIN);
        return productService.addProduct(product);
    }

    @PutMapping("/{productId}/stock")
    public Product updateStock(@RequestHeader("X-USER-ROLE") String role,
                               @PathVariable String productId,
                               @RequestBody Map<String, Integer> body) {
        roleGuardService.requireRole(role, UserRole.MANAGER, UserRole.ADMIN);
        return productService.updateStock(productId, body.getOrDefault("stockQuantity", 0));
    }
}
