package com.example.productmanagement.controller;

import com.example.productmanagement.entity.Order;
import com.example.productmanagement.entity.Product;
import com.example.productmanagement.service.ProductService;
import com.example.productmanagement.service.ProductService.OrderDTO;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/by-user")
    public List<Product> getProductsByUser(@RequestParam Long userId) {
        return productService.getProductsByUser(userId);
    }

    @PostMapping("/buy")
    public Order buyProduct(@RequestParam Long userId,
                            @RequestParam Long productId,
                            @RequestParam int amount) {
        return productService.buyProduct(userId, productId, amount);
    }

    @GetMapping("/orders")
    public List<OrderDTO> getOrders(@RequestParam Long userId) {
        return productService.getOrdersByUser(userId);
    }
}