package com.bookstore.service;

import com.bookstore.entity.Category;
import java.util.List;

public interface CategoryService {
    Category add(Category c);
    List<Category> getAll();
    Category getById(int id);
    Category update(int id, Category c);
    void delete(int id);
}