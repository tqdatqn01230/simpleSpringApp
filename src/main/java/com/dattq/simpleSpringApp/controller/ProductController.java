package com.dattq.simpleSpringApp.controller;

import com.dattq.simpleSpringApp.model.Product;
import com.dattq.simpleSpringApp.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        logger.info("Getting all products");
        List<Product> products = productService.getAllProducts();
        logger.info("Retrieved {} products", products.size());
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        logger.info("Getting product with id: {}", id);
        Product product = productService.getProductById(id);
        if (product != null) {
            logger.info("Product found: {}", product.getName());
            return ResponseEntity.ok(product);
        } else {
            logger.warn("Product not found with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        logger.info("Getting products by category: {}", category);
        List<Product> products = productService.getProductsByCategory(category);
        logger.info("Found {} products in category: {}", products.size(), category);
        return ResponseEntity.ok(products);
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        logger.info("Creating new product: {}", product.getName());
        Product createdProduct = productService.createProduct(product);
        logger.info("Product created successfully with id: {}", createdProduct.getId());
        return ResponseEntity.ok(createdProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        logger.info("Updating product with id: {}", id);
        Product updatedProduct = productService.updateProduct(id, product);
        if (updatedProduct != null) {
            logger.info("Product updated successfully: {}", updatedProduct.getName());
            return ResponseEntity.ok(updatedProduct);
        } else {
            logger.warn("Product not found for update with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        logger.info("Deleting product with id: {}", id);
        boolean deleted = productService.deleteProduct(id);
        if (deleted) {
            logger.info("Product deleted successfully with id: {}", id);
            return ResponseEntity.ok().build();
        } else {
            logger.warn("Product not found for deletion with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}

