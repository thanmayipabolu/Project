package com.bookstore.controller;

import com.bookstore.service.WishlistService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    @PostMapping
    public String addToWishlist(@RequestParam int userId,
                                @RequestParam int bookId) {
        wishlistService.addToWishlist(userId, bookId);
        return "Book added to wishlist";
    }

    @DeleteMapping
    public String removeFromWishlist(@RequestParam int wishlistId) {
        wishlistService.removeFromWishlist(wishlistId);
        return "Book removed from wishlist";
    }
}