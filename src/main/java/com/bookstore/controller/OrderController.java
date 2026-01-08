package com.bookstore.controller;

import com.bookstore.entity.Order;
import com.bookstore.entity.OrderStatus;
import com.bookstore.service.OrderService;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // 🔒 ADMIN ONLY
    @PutMapping("/{orderId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public Order updateStatus(
            @PathVariable int orderId,
            @RequestParam OrderStatus status) {

        return orderService.updateOrderStatus(orderId, status);
    }
    
 // ✅ USER PLACES ORDER
    @PostMapping("/place/{bookId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public Order placeOrder(@PathVariable int bookId) {
        return orderService.placeOrder(bookId);
    }

    // ✅ USER CANCEL ORDER (BEFORE SHIPPED)
    @PutMapping("/{orderId}/cancel")
    @PreAuthorize("hasRole('CUSTOMER')")
    public Order cancelOrder(@PathVariable int orderId) {
        return orderService.cancelOrder(orderId);
    }

    
}
