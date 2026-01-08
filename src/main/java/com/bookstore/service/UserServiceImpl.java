package com.bookstore.service;

import com.bookstore.entity.User;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;

    public UserServiceImpl(UserRepository repo) {
        this.repo = repo;
    }
    @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    @Override
    public User getUserById(int id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id " + id));
    }

    @Override
    public void deleteUser(int id) {

        // 🔒 Get logged-in user
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        String loggedInEmail = authentication.getName();

        User loggedInUser = repo.findByEmail(loggedInEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Logged-in user not found"));

        // ❌ Prevent admin from deleting themselves
        if (loggedInUser.getId() == id) {
            throw new RuntimeException("Admin cannot delete themselves");
        }

        User userToDelete = repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id " + id));

        repo.delete(userToDelete);
    }
}
