package com.battery99.controller;

import com.battery99.model.Product;
import com.battery99.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private ProductService service;

    // ✅ GET PRODUCTS
    @GetMapping
    public List<Product> getProducts(@RequestParam(required = false) String type) {
        return service.getProducts(type);
    }

    // ✅ ADD PRODUCT (THIS WAS MISSING)
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return service.saveProduct(product);
    }
    // DELETE
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }
}