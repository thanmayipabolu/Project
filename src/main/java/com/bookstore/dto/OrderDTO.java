package com.bookstore.dto;

import java.time.LocalDateTime;

public class OrderDTO {

    private int orderId;
    private double totalAmount;
    private String status;
    private LocalDateTime orderDate;

    // getters & setters
    public int getOrderId() {
        return orderId;
    }
 
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
 
    public double getTotalAmount() {
        return totalAmount;
    }
 
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
 
    public String getStatus() {
        return status;
    }
 
    public void setStatus(String status) {
        this.status = status;
    }
 
    public LocalDateTime getOrderDate() {
        return orderDate;
    }
 
    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }
}