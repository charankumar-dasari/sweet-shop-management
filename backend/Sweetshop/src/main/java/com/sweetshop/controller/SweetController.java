package com.sweetshop.controller;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sweetshop.entity.Order;
import com.sweetshop.entity.Sweet;
import com.sweetshop.repository.OrderRepository;
import com.sweetshop.repository.SweetRepository;

@RestController
@RequestMapping("/api/sweets")
@CrossOrigin("*")
public class SweetController {

    @Autowired private SweetRepository repo;
    @Autowired private OrderRepository orderRepo;

    @GetMapping
    public List<Sweet> all() {
        return repo.findAll();
    }

    @PostMapping
    public Sweet add(@RequestBody Sweet s) {
        return repo.save(s);
    }

    @PutMapping("/{id}")
    public Sweet update(@PathVariable Long id, @RequestBody Sweet s) {
        Sweet old = repo.findById(id).orElseThrow();
        old.setName(s.getName());
        old.setCategory(s.getCategory());
        old.setPrice(s.getPrice());
        old.setQuantity(s.getQuantity());
        return repo.save(old);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }

    // ✅ WORKING BUY API
    @PostMapping("/{id}/purchase")
    public Sweet purchase(
        @PathVariable Long id,
        @RequestParam String username
    ) {
        Sweet s = repo.findById(id).orElseThrow();

        if (s.getQuantity() <= 0)
            throw new RuntimeException("Out of stock");

        s.setQuantity(s.getQuantity() - 1);
        repo.save(s);

        Order o = new Order();
        o.setUsername(username);
        o.setSweetName(s.getName());
        o.setPrice(s.getPrice());
        o.setQuantity(1);
        o.setOrderDate(LocalDateTime.now());
        orderRepo.save(o);

        return s;
    }
}
