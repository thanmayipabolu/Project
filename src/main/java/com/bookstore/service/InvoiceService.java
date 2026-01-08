package com.bookstore.service;

import com.bookstore.entity.Order;
import org.springframework.stereotype.Service;

@Service
public class InvoiceService {

    public String generateInvoiceNumber(Order order) {
        return "INV-" + order.getId() + "-" + System.currentTimeMillis();
    }
}

