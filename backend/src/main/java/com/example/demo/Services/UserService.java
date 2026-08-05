package com.example.demo.Services;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Models.User;
import com.example.demo.repository.UserRepository;


@Service
public class UserService {

      /*
     * Final means the reference cannot change.
     */
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    /*
     * Constructor Injection
     *
     * Spring automatically injects UserRepository.
     */
  public UserService(UserRepository userRepository,
                   PasswordEncoder passwordEncoder) {

    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
}

    /*
     * Save user to database
     */
//     public User createUser(User user) {
// user.setPassword(
//         passwordEncoder.encode(user.getPassword())
// );

// return userRepository.save(user);    }



public User createUser(User user) {

    if (userRepository
            .findByEmail(user.getEmail())
            .isPresent()) {

        throw new RuntimeException(
                "Email already exists");
    }

    user.setPassword(
            passwordEncoder.encode(
                    user.getPassword()));

    return userRepository.save(user);
}

    /*
     * Get all users
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /*
     * Get user by id
     */
    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    /*
     * Delete user
     */
    public void deleteUser(Long id) {

        userRepository.deleteById(id);
    }
}
