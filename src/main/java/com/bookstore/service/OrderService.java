package com.bookstore.service;

import com.bookstore.entity.Order;
import com.bookstore.entity.OrderStatus;

import java.util.List;

public interface OrderService {
    Order placeOrder(int bookId);
    List<Order> getOrdersByUser(int userId);
    Order updateOrderStatus(int orderId, OrderStatus status);
    Order cancelOrder(int orderId);
}