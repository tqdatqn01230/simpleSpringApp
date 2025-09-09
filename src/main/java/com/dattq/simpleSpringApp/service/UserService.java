package com.dattq.simpleSpringApp.service;

import com.dattq.simpleSpringApp.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.sleuth.annotation.NewSpan;
import org.springframework.cloud.sleuth.annotation.SpanTag;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final List<User> users = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public UserService() {
        // Initialize with some sample data
        initializeSampleData();
    }

    public List<User> getAllUsers() {
        logger.info("Service: Getting all users");
        // Simulate some processing time
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        logger.info("Service: Retrieved {} users", users.size());
        return new ArrayList<>(users);
    }

    @NewSpan("get-user-by-id")
    public User getUserById(@SpanTag("user.id") Long id) {
        logger.info("Service: Getting user with id: {}", id);
        // Simulate some processing time
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        Optional<User> user = users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst();
        
        if (user.isPresent()) {
            logger.info("Service: User found: {}", user.get().getName());
            return user.get();
        } else {
            logger.warn("Service: User not found with id: {}", id);
            return null;
        }
    }

    @NewSpan("create-user")
    public User createUser(@SpanTag("user.name") User user) {
        logger.info("Service: Creating new user: {}", user.getName());
        // Simulate some processing time
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        user.setId(idGenerator.getAndIncrement());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        users.add(user);
        
        logger.info("Service: User created successfully with id: {}", user.getId());
        return user;
    }

    @NewSpan("update-user")
    public User updateUser(@SpanTag("user.id") Long id, @SpanTag("user.name") User user) {
        logger.info("Service: Updating user with id: {}", id);
        // Simulate some processing time
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        for (int i = 0; i < users.size(); i++) {
            User existingUser = users.get(i);
            if (existingUser.getId().equals(id)) {
                user.setId(id);
                user.setCreatedAt(existingUser.getCreatedAt());
                user.setUpdatedAt(LocalDateTime.now());
                users.set(i, user);
                logger.info("Service: User updated successfully: {}", user.getName());
                return user;
            }
        }
        
        logger.warn("Service: User not found for update with id: {}", id);
        return null;
    }

    @NewSpan("delete-user")
    public boolean deleteUser(@SpanTag("user.id") Long id) {
        logger.info("Service: Deleting user with id: {}", id);
        // Simulate some processing time
        try {
            Thread.sleep(75);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        boolean removed = users.removeIf(user -> user.getId().equals(id));
        if (removed) {
            logger.info("Service: User deleted successfully with id: {}", id);
        } else {
            logger.warn("Service: User not found for deletion with id: {}", id);
        }
        return removed;
    }

    private void initializeSampleData() {
        logger.info("Service: Initializing sample user data");
        users.add(new User("John Doe", "john.doe@example.com", "+1234567890"));
        users.add(new User("Jane Smith", "jane.smith@example.com", "+0987654321"));
        users.add(new User("Bob Johnson", "bob.johnson@example.com", "+1122334455"));
        
        // Set IDs for sample data
        for (User user : users) {
            user.setId(idGenerator.getAndIncrement());
        }
        
        logger.info("Service: Initialized {} sample users", users.size());
    }
}
