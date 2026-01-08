package com.bookstore.controller;

import com.bookstore.service.CartService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam int userId,
                            @RequestParam int bookId,
                            @RequestParam int quantity) {
        cartService.addToCart(userId, bookId, quantity);
        return "Book added to cart";
    }

    @DeleteMapping("/remove")
    public String removeFromCart(@RequestParam int cartItemId) {
        cartService.removeFromCart(cartItemId);
        return "Item removed from cart";
    }
}

