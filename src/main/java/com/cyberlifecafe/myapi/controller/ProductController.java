package com.cyberlifecafe.myapi.controller;

import com.cyberlifecafe.myapi.model.Product;
import com.cyberlifecafe.myapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        try {
            Product product = productRepository.findById(id);
            return product != null ? ResponseEntity.ok(product) : ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<String> createProduct(@RequestBody Product product) {
        int result = productRepository.save(product);
        return result > 0 ? ResponseEntity.ok("Created") : ResponseEntity.badRequest().body("Error");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        int result = productRepository.update(id, productDetails);
        return result > 0 ? ResponseEntity.ok("Updated") : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        int result = productRepository.delete(id);
        return result > 0 ? ResponseEntity.ok("Deleted") : ResponseEntity.notFound().build();
    }
}
