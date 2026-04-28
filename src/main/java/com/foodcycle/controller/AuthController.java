package com.foodcycle.controller;

import com.foodcycle.model.User;
import com.foodcycle.service.UserService;
import com.foodcycle.dto.SignupRequest;
import com.foodcycle.dto.LoginRequest;
import com.foodcycle.dto.SignupResponse;
import com.foodcycle.dto.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS}, allowCredentials = "true")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Register a new user
     * POST /api/auth/signup
     */
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@Valid @RequestBody SignupRequest signupRequest, BindingResult bindingResult) {
        try {
            // Check for validation errors
            if (bindingResult.hasErrors()) {
                String errors = bindingResult.getAllErrors().stream()
                        .map(error -> error.getDefaultMessage())
                        .collect(Collectors.joining(", "));
                SignupResponse response = new SignupResponse("Validation failed: " + errors, false, null);
                return ResponseEntity.badRequest().body(response);
            }

            // Register user
            User user = userService.registerUser(signupRequest);

            // Create success response
            SignupResponse response = new SignupResponse(
                    "Account created successfully. Please log in with your credentials.",
                    true,
                    user.getEmail()
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (IllegalArgumentException e) {
            SignupResponse response = new SignupResponse("Signup failed: " + e.getMessage(), false, null);
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            SignupResponse response = new SignupResponse("Signup failed: An unexpected error occurred", false, null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Authenticate user
     * POST /api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest, BindingResult bindingResult) {
        try {
            // Check for validation errors
            if (bindingResult.hasErrors()) {
                String errors = bindingResult.getAllErrors().stream()
                        .map(error -> error.getDefaultMessage())
                        .collect(Collectors.joining(", "));
                LoginResponse response = new LoginResponse("Validation failed: " + errors, null, null, null, false);
                return ResponseEntity.badRequest().body(response);
            }

            // Authenticate user
            User user = userService.loginUser(loginRequest);

            // Create success response
            LoginResponse response = new LoginResponse(
                    "Login successful",
                    user.getRole().toString(),
                    user.getFullName(),
                    user.getEmail(),
                    true
            );

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            LoginResponse response = new LoginResponse("Login failed: " + e.getMessage(), null, null, null, false);
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            LoginResponse response = new LoginResponse("Login failed: An unexpected error occurred", null, null, null, false);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Health check endpoint
     * GET /api/auth/health
     */
    @GetMapping("/health")
    public ResponseEntity<?> health() {
        return ResponseEntity.ok().body("{\"status\": \"Backend is running\", \"timestamp\": \"" + java.time.LocalDateTime.now() + "\"}");
    }
}
