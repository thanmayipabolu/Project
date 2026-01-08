package com.bookstore.repository;

import com.bookstore.entity.Review;
import com.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Integer> {

    List<Review> findByBook(Book book);
}