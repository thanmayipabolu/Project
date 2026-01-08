package com.bookstore.controller;

import com.bookstore.service.ReviewService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public String addReview(@RequestParam int userId,
                            @RequestParam int bookId,
                            @RequestParam int rating,
                            @RequestParam String comment) {
        reviewService.addReview(userId, bookId, rating, comment);
        return "Review submitted";
    }
}