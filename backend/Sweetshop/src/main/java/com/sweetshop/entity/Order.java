package com.sweetshop.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String sweetName;
    private double price;
    private int quantity;
    private LocalDateTime orderDate;

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getSweetName() { return sweetName; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public LocalDateTime getOrderDate() { return orderDate; }

    public void setId(Long id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setSweetName(String sweetName) { this.sweetName = sweetName; }
    public void setPrice(double price) { this.price = price; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
}
