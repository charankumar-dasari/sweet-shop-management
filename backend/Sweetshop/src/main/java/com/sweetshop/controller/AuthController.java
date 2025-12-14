package com.sweetshop.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.sweetshop.entity.User;
import com.sweetshop.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        if (repo.findByUsername(user.getUsername()).isPresent())
            return "Username already exists";

        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole("USER");
        repo.save(user);
        return "Registered Successfully";
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody User user) {
        Map<String,String> res = new HashMap<>();
        User dbUser = repo.findByUsername(user.getUsername()).orElse(null);

        if (dbUser != null && encoder.matches(user.getPassword(), dbUser.getPassword())) {
            res.put("status","SUCCESS");
            res.put("role", dbUser.getRole());
            return res;
        }
        res.put("status","FAIL");
        return res;
    }
}
