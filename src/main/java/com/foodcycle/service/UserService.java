package com.foodcycle.service;

import com.foodcycle.model.User;
import com.foodcycle.model.UserRole;
import com.foodcycle.repository.UserRepository;
import com.foodcycle.dto.SignupRequest;
import com.foodcycle.dto.LoginRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    /**
     * Register a new user
     * @param signupRequest signup request data
     * @return the created user
     * @throws IllegalArgumentException if email already exists or invalid role
     */
    public User registerUser(SignupRequest signupRequest) {
        // Validate email uniqueness
        if (checkIfEmailExists(signupRequest.getEmail())) {
            throw new IllegalArgumentException("Email already registered: " + signupRequest.getEmail());
        }

        // Validate and convert role
        UserRole userRole;
        try {
            userRole = UserRole.fromString(signupRequest.getRole());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid role: " + signupRequest.getRole());
        }

        // Create new user with encrypted password
        User user = new User();
        user.setFullName(signupRequest.getFullName());
        user.setEmail(signupRequest.getEmail());
        user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        user.setRole(userRole);
        user.setIsActive(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        // Save and return user
        User savedUser = userRepository.save(user);
        System.out.println("User registered successfully: " + savedUser.getEmail());
        return savedUser;
    }

    /**
     * Authenticate user with email and password
     * @param loginRequest login request data
     * @return the authenticated user
     * @throws IllegalArgumentException if user not found or password incorrect
     */
    public User loginUser(LoginRequest loginRequest) {
        // Find user by email
        Optional<User> userOptional = userRepository.findByEmail(loginRequest.getEmail());

        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("User not found with email: " + loginRequest.getEmail());
        }

        User user = userOptional.get();

        // Check if user is active
        if (!user.getIsActive()) {
            throw new IllegalArgumentException("User account is deactivated");
        }

        // Verify password
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid password");
        }

        System.out.println("User logged in successfully: " + user.getEmail());
        return user;
    }

    /**
     * Check if email already exists in database
     * @param email the email to check
     * @return true if email exists, false otherwise
     */
    public boolean checkIfEmailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    /**
     * Find user by email
     * @param email the email address
     * @return Optional containing the user if found
     */
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * Get user by ID
     * @param id the user ID
     * @return Optional containing the user if found
     */
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    /**
     * Deactivate user account
     * @param id the user ID
     * @throws IllegalArgumentException if user not found
     */
    public void deactivateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + id));
        user.setIsActive(false);
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);
    }

    /**
     * Activate user account
     * @param id the user ID
     * @throws IllegalArgumentException if user not found
     */
    public void activateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + id));
        user.setIsActive(true);
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);
    }

    /**
     * Update user password
     * @param id the user ID
     * @param newPassword the new password
     * @throws IllegalArgumentException if user not found
     */
    public void updatePassword(Long id, String newPassword) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + id));
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);
    }

    /**
     * Count users by role
     * @param role the role
     * @return count of users with the specified role
     */
    public Long countUsersByRole(UserRole role) {
        return userRepository.countByRole(role.toString());
    }
}
