package com.bookstore.service;

import com.bookstore.entity.Book;
import com.bookstore.entity.Category;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;

    public BookServiceImpl(BookRepository bookRepository,
                           CategoryRepository categoryRepository) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
    }

    // ================= CREATE BOOK =================
    @Override
    public Book addBook(Book book) {

        // 🔒 SAFETY: Attach managed Category
        if (book.getCategory() != null) {
            int categoryId = book.getCategory().getId();

            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() ->
                            new RuntimeException("Category not found with id " + categoryId));

            book.setCategory(category);
        }

        return bookRepository.save(book);
    }

    // ================= GET ALL BOOKS =================
    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // ================= GET BOOK BY ID =================
    @Override
    public Book getBookById(int id) {
        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found with id " + id));
    }

    // ================= UPDATE BOOK =================
    @Override
    public Book updateBook(int id, Book book) {

        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found with id " + id));

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setPrice(book.getPrice());
        existingBook.setStockQuantity(book.getStockQuantity());
        existingBook.setDescription(book.getDescription());
        existingBook.setImageUrl(book.getImageUrl());

        // 🔒 SAFETY: Attach managed Category
        if (book.getCategory() != null) {
            int categoryId = book.getCategory().getId();

            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() ->
                            new RuntimeException("Category not found with id " + categoryId));

            existingBook.setCategory(category);
        }

        return bookRepository.save(existingBook);
    }

    // ================= DELETE BOOK =================
    @Override
    public void deleteBook(int id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found with id " + id));

        bookRepository.delete(book);
    }
}
