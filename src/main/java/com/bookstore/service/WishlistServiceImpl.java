package com.bookstore.service;

import com.bookstore.entity.*;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.*;
import org.springframework.stereotype.Service;

@Service
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository repo;
    private final UserRepository userRepo;
    private final BookRepository bookRepo;

    public WishlistServiceImpl(WishlistRepository repo,
                               UserRepository userRepo,
                               BookRepository bookRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
        this.bookRepo = bookRepo;
    }

    @Override
    public void addToWishlist(int userId, int bookId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        Wishlist w = new Wishlist();
        w.setUser(user);
        w.setBook(book);
        repo.save(w);
    }

    @Override
    public void removeFromWishlist(int wishlistId) {
        if (!repo.existsById(wishlistId)) {
            throw new ResourceNotFoundException("Wishlist item not found");
        }
        repo.deleteById(wishlistId);
    }
}