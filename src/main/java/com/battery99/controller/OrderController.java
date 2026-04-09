package com.battery99.controller;

import com.battery99.model.Order;
import com.battery99.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderService service;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @PostMapping
    public Order create(@RequestBody Order order) {
        Order saved = service.save(order);
        messagingTemplate.convertAndSend("/topic/orders", saved);
        return saved;
    }

    @GetMapping
    public List<Order> getAll() {
        return service.getAll();
    }
    
    
    @PatchMapping("/{id}")
    public Order updateOrder(
            @PathVariable Long id,
            @RequestBody Order updateRequest
    ) {
        return service.updateOrder(id, updateRequest);
    }
}