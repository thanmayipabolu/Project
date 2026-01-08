package com.bookstore.service;

import com.bookstore.entity.User;

public interface UserService {
    User getUserById(int id);
    void deleteUser(int id);
    
}




