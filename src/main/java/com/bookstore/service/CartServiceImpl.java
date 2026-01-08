package com.bookstore.service;

import com.bookstore.entity.*;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.*;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepo;
    private final CartItemRepository itemRepo;
    private final UserRepository userRepo;
    private final BookRepository bookRepo;

    public CartServiceImpl(CartRepository cartRepo,
                           CartItemRepository itemRepo,
                           UserRepository userRepo,
                           BookRepository bookRepo) {
        this.cartRepo = cartRepo;
        this.itemRepo = itemRepo;
        this.userRepo = userRepo;
        this.bookRepo = bookRepo;
    }

    @Override
    public void addToCart(int userId, int bookId, int quantity) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        Cart cart = cartRepo.findByUser(user).orElseGet(() -> {
            Cart c = new Cart();
            c.setUser(user);
            return cartRepo.save(c);
        });

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setBook(book);
        item.setQuantity(quantity);
        itemRepo.save(item);
    }

    @Override
    public void removeFromCart(int cartItemId) {
        if (!itemRepo.existsById(cartItemId)) {
            throw new ResourceNotFoundException("Cart item not found");
        }
        itemRepo.deleteById(cartItemId);
    }
}
