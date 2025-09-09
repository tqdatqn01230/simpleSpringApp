package com.dattq.simpleSpringApp.service;

import com.dattq.simpleSpringApp.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.sleuth.annotation.NewSpan;
import org.springframework.cloud.sleuth.annotation.SpanTag;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);
    private final List<Product> products = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ProductService() {
        // Initialize with some sample data
        initializeSampleData();
    }

    @NewSpan("get-all-products")
    public List<Product> getAllProducts() {
        logger.info("Service: Getting all products");
        // Simulate some processing time
        try {
            Thread.sleep(120);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        logger.info("Service: Retrieved {} products", products.size());
        return new ArrayList<>(products);
    }

    @NewSpan("get-product-by-id")
    public Product getProductById(@SpanTag("product.id") Long id) {
        logger.info("Service: Getting product with id: {}", id);
        // Simulate some processing time
        try {
            Thread.sleep(60);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        Optional<Product> product = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
        
        if (product.isPresent()) {
            logger.info("Service: Product found: {}", product.get().getName());
            return product.get();
        } else {
            logger.warn("Service: Product not found with id: {}", id);
            return null;
        }
    }

    @NewSpan("get-products-by-category")
    public List<Product> getProductsByCategory(@SpanTag("product.category") String category) {
        logger.info("Service: Getting products by category: {}", category);
        // Simulate some processing time
        try {
            Thread.sleep(80);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        List<Product> filteredProducts = products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
        
        logger.info("Service: Found {} products in category: {}", filteredProducts.size(), category);
        return filteredProducts;
    }

    @NewSpan("create-product")
    public Product createProduct(@SpanTag("product.name") Product product) {
        logger.info("Service: Creating new product: {}", product.getName());
        // Simulate some processing time
        try {
            Thread.sleep(180);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        product.setId(idGenerator.getAndIncrement());
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        products.add(product);
        
        logger.info("Service: Product created successfully with id: {}", product.getId());
        return product;
    }

    @NewSpan("update-product")
    public Product updateProduct(@SpanTag("product.id") Long id, @SpanTag("product.name") Product product) {
        logger.info("Service: Updating product with id: {}", id);
        // Simulate some processing time
        try {
            Thread.sleep(120);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        for (int i = 0; i < products.size(); i++) {
            Product existingProduct = products.get(i);
            if (existingProduct.getId().equals(id)) {
                product.setId(id);
                product.setCreatedAt(existingProduct.getCreatedAt());
                product.setUpdatedAt(LocalDateTime.now());
                products.set(i, product);
                logger.info("Service: Product updated successfully: {}", product.getName());
                return product;
            }
        }
        
        logger.warn("Service: Product not found for update with id: {}", id);
        return null;
    }

    @NewSpan("delete-product")
    public boolean deleteProduct(@SpanTag("product.id") Long id) {
        logger.info("Service: Deleting product with id: {}", id);
        // Simulate some processing time
        try {
            Thread.sleep(90);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        boolean removed = products.removeIf(product -> product.getId().equals(id));
        if (removed) {
            logger.info("Service: Product deleted successfully with id: {}", id);
        } else {
            logger.warn("Service: Product not found for deletion with id: {}", id);
        }
        return removed;
    }

    private void initializeSampleData() {
        logger.info("Service: Initializing sample product data");
        products.add(new Product("Laptop", "High-performance laptop", new BigDecimal("999.99"), "Electronics", 50));
        products.add(new Product("Smartphone", "Latest smartphone model", new BigDecimal("699.99"), "Electronics", 100));
        products.add(new Product("Coffee Maker", "Automatic coffee maker", new BigDecimal("149.99"), "Appliances", 25));
        products.add(new Product("Running Shoes", "Comfortable running shoes", new BigDecimal("89.99"), "Sports", 75));
        products.add(new Product("Book", "Programming guide", new BigDecimal("29.99"), "Books", 200));
        
        // Set IDs for sample data
        for (Product product : products) {
            product.setId(idGenerator.getAndIncrement());
        }
        
        logger.info("Service: Initialized {} sample products", products.size());
    }
}


