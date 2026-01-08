package com.bookstore.service;

public interface CartService {
    void addToCart(int userId, int bookId, int quantity);
    void removeFromCart(int cartItemId);
}
