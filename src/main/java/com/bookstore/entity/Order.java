package com.bookstore.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double totalAmount;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;


    private LocalDateTime orderDate;
   
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // getters & setters
    public int getId() {
        return id;
    }
 
    public void setId(int id) {
        this.id = id;
    }
 
    public double getTotalAmount() {
        return totalAmount;
    }
 
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
 
    public OrderStatus getStatus() {
        return status;
    }
 
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
 
    public LocalDateTime getOrderDate() {
        return orderDate;
    }
 
    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }
 
    public User getUser() {
        return user;
    }
 
    public void setUser(User user) {
        this.user = user;
    }
}