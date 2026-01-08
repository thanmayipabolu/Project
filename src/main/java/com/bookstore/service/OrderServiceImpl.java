package com.bookstore.service;

import com.bookstore.entity.Order;
import com.bookstore.entity.OrderStatus;
import com.bookstore.entity.User;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.OrderRepository;
import com.bookstore.repository.UserRepository;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final UserRepository userRepo;

    public OrderServiceImpl(OrderRepository orderRepo,
                            UserRepository userRepo) {
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
    }

    @Override
    public Order placeOrder(int bookId) {

        Authentication auth = SecurityContextHolder
                .getContext().getAuthentication();

        String email = auth.getName(); // logged-in user email

        User user = userRepo.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PLACED);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(0);

        // later: associate bookId → orderItems

        return orderRepo.save(order);
    }


    @Override
    public List<Order> getOrdersByUser(int userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return orderRepo.findByUser(user);
    }

    // ✅ ADMIN ACTION
    @Override
    public Order updateOrderStatus(int orderId, OrderStatus status) {

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        // ❌ Prevent invalid transitions if needed
        if (order.getStatus() == OrderStatus.DELIVERED) {
            throw new RuntimeException("Delivered orders cannot be updated");
        }

        order.setStatus(status);
        return orderRepo.save(order);
    }

    @Override
    public Order cancelOrder(int orderId) {

        Authentication auth = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String email = auth.getName(); // logged-in user

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        // 🔒 ensure ownership
        if (!order.getUser().getEmail().equals(email)) {
            throw new RuntimeException("You are not allowed to cancel this order");
        }

        // ❌ cancel only before shipped
        if (order.getStatus() != OrderStatus.PLACED) {
            throw new RuntimeException("Order cannot be cancelled after shipping");
        }

        order.setStatus(OrderStatus.CANCELLED);
        return orderRepo.save(order);
    }


}
