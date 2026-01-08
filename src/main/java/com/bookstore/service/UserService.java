package com.bookstore.service;

import com.bookstore.entity.User;
import java.util.*;

public interface UserService {
    User getUserById(int id);
    void deleteUser(int id);
    List<User> getAllUsers();
    
}




