package com.sweetshop.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sweetshop.entity.Order;
import com.sweetshop.repository.OrderRepository;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired private OrderRepository repo;

    @GetMapping("/{username}")
    public List<Order> getOrders(@PathVariable String username) {
        return repo.findByUsername(username);
    }
}
