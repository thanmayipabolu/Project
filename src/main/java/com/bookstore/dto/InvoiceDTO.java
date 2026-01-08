package com.bookstore.dto;

import java.time.LocalDateTime;

public class InvoiceDTO {

    private String invoiceNumber;
    private int orderId;
    private double totalAmount;
    private LocalDateTime generatedDate;

    // getters & setters
    public String getInvoiceNumber() {
        return invoiceNumber;
    }
 
    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }
 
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
 
    public LocalDateTime getGeneratedDate() {
        return generatedDate;
    }
 
    public void setGeneratedDate(LocalDateTime generatedDate) {
        this.generatedDate = generatedDate;
    }
}