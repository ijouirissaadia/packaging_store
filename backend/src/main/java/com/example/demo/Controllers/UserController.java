package com.example.demo.Controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Models.User;
import com.example.demo.Services.UserService;

@RestController



    @RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    /*
     * Constructor Injection
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }



    /*
     * Create user
     *
     * POST:
     * /api/users
     */
    @PostMapping
    public User createUser(
            @RequestBody User user) {

        return userService.createUser(user);
    }

    /*
     * Get all users
     *
     * GET:
     * /api/users
     */
    @GetMapping
    public List<User> getAllUsers() {

        return userService.getAllUsers();
    }

    /*
     * Get user by id
     *
     * GET:
     * /api/users/1
     */
    @GetMapping("/{id}")
    public User getUserById(
            @PathVariable Long id) {

        return userService.getUserById(id);
    }

    /*
     * Delete user
     *
     * DELETE:
     * /api/users/1
     */
    @DeleteMapping("/{id}")
    public void deleteUser(
            @PathVariable Long id) {

        userService.deleteUser(id);
    }
}

