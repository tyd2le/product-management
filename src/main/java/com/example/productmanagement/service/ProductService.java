package com.example.productmanagement.service;

import com.example.productmanagement.entity.*;
import com.example.productmanagement.repository.ProductRepository;
import com.example.productmanagement.repository.UserRepository;
import com.example.productmanagement.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public ProductService(ProductRepository productRepository,
                          UserRepository userRepository,
                          OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getProductsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        if (user.getRole() == Role.USER) {
            return productRepository.findByType(ProductType.NORMAL);
        }

        return productRepository.findAll();
    }

    public Order buyProduct(Long userId, Long productId, int amount) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Товар не найден"));

        if (product.getType() == ProductType.VIP && user.getRole() == Role.USER) {
            throw new RuntimeException("Недостаточно прав для покупки VIP товара");
        }

        if (product.getQuantity() < amount) {
            throw new RuntimeException("Недостаточно товара на складе");
        }

        // уменьшаем количество
        product.setQuantity(product.getQuantity() - amount);
        productRepository.save(product);

        // создаём заказ
        Order order = new Order(user, LocalDateTime.now());
        OrderItem item = new OrderItem(order, product, amount, product.getPrice());
        order.setItems(List.of(item));

        return orderRepository.save(order);
    }

    public List<OrderDTO> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId).stream()
            .map(order -> new OrderDTO(
                order.getId(),
                order.getCreatedAt(),
                order.getItems().stream()
                    .map(i -> new OrderItemDTO(i.getProduct().getName(), i.getQuantity(), i.getPrice()))
                    .toList()
            ))
            .toList();
    }

    public record OrderItemDTO(String productName, int quantity, double price) {}

    public record OrderDTO(Long id, LocalDateTime createdAt, List<OrderItemDTO> items) {}
}