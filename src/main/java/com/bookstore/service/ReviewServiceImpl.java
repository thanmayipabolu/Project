package com.bookstore.service;

import com.bookstore.entity.*;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository repo;
    private final UserRepository userRepo;
    private final BookRepository bookRepo;

    public ReviewServiceImpl(ReviewRepository repo,
                             UserRepository userRepo,
                             BookRepository bookRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
        this.bookRepo = bookRepo;
    }

    @Override
    public void addReview(int userId, int bookId, int rating, String comment) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        Review r = new Review();
        r.setUser(user);
        r.setBook(book);
        r.setRating(rating);
        r.setComment(comment);
        r.setReviewDate(LocalDateTime.now());
        repo.save(r);
    }
}