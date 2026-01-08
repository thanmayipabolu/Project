package com.bookstore.service;

public interface ReviewService {
    void addReview(int userId, int bookId, int rating, String comment);
}