package com.bookstore.service;

import com.bookstore.entity.User;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;

    public UserServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public User getUserById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
    public void deleteUser(int id) {

        User user = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id " + id));

        repo.delete(user);
    }

}
