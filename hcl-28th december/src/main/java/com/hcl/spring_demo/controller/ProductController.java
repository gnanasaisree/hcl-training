package com.hcl.spring_demo.controller;

import com.hcl.spring_demo.model.Product;
import com.hcl.spring_demo.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    // Constructor injection: Spring provides the ProductRepository dependency.
    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Create a product
    @PostMapping
    public Product save(@RequestBody Product product) {
        return productRepository.save(product);
    }

    // Get all products
    @GetMapping
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    // Get a product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    // Update a product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Integer id, @RequestBody Product product) {
        Product existingProduct = productRepository.findById(id).orElse(null);

        if (existingProduct == null) {
            return null;
        }

        existingProduct.setName(product.getName());
        existingProduct.setQty(product.getQty());
        existingProduct.setPrice(product.getPrice());

        return productRepository.save(existingProduct);
    }

    // Delete a product by ID
    @DeleteMapping("/{id}")
    public String deleteProductById(@PathVariable Integer id) {
        Product existingProduct = productRepository.findById(id).orElse(null);

        if (existingProduct == null) {
            return "Product not found";
        }

        productRepository.delete(existingProduct);
        return "Product deleted";
    }
}
