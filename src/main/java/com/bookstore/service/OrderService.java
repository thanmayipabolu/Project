package com.bookstore.service;

import com.bookstore.entity.Order;
import java.util.List;

public interface OrderService {
    Order placeOrder(int userId);
    List<Order> getOrdersByUser(int userId);
}