package com.battery99.service;

import com.battery99.model.Order;
import com.battery99.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    public Order save(Order order) {
        return repo.save(order);
    }

    public List<Order> getAll() {
        return repo.findAll();
    }
    
    public Order updateOrder(Long id, Order updateRequest) {

        Order order = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // ✅ update price
        if (updateRequest.getPrice() != null) {
            order.setPrice(updateRequest.getPrice());
        }

        // ✅ update status
        if (updateRequest.getStatus() != null) {
            order.setStatus(updateRequest.getStatus());
        }

        // ✅ update comment
        if (updateRequest.getComment() != null) {
            order.setComment(updateRequest.getComment());
        }

        return repo.save(order);
    }
    
}