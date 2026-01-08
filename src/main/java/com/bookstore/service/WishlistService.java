package com.bookstore.service;

public interface WishlistService {
    void addToWishlist(int userId, int bookId);
    void removeFromWishlist(int wishlistId);
}