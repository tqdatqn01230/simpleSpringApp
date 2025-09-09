package com.dattq.simpleSpringApp.controller;

import com.dattq.simpleSpringApp.model.User;
import com.dattq.simpleSpringApp.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        logger.info("Getting all users");
        List<User> users = userService.getAllUsers();
        logger.info("Retrieved {} users", users.size());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        logger.info("Getting user with id: {}", id);
        logger.info(MDC.get("traceId"));
        logger.info(MDC.get("spanId"));


        User user = userService.getUserById(id);
        if (user != null) {
            logger.info("User found: {}", user.getName());
            return ResponseEntity.ok(user);
        } else {
            logger.warn("User not found with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        logger.info("Creating new user: {}", user.getName());
        User createdUser = userService.createUser(user);
        logger.info("User created successfully with id: {}", createdUser.getId());
        return ResponseEntity.ok(createdUser);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        logger.info("Updating user with id: {}", id);
        User updatedUser = userService.updateUser(id, user);
        if (updatedUser != null) {
            logger.info("User updated successfully: {}", updatedUser.getName());
            return ResponseEntity.ok(updatedUser);
        } else {
            logger.warn("User not found for update with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        logger.info("Deleting user with id: {}", id);
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            logger.info("User deleted successfully with id: {}", id);
            return ResponseEntity.ok().build();
        } else {
            logger.warn("User not found for deletion with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}

