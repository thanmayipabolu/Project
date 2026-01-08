package com.bookstore.service;

import com.bookstore.entity.Book;
import java.util.List;

public interface BookService {

    Book addBook(Book book);

    List<Book> getAllBooks();

    Book getBookById(int id);

    Book updateBook(int id, Book book);

    void deleteBook(int id);
}