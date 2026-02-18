//package com.example.grpc.controller;
//
//import com.example.grpc.service.JwtTokenService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.Map;
//
///**
// * REST Controller for JWT Token Management
// *
// * This provides HTTP endpoints for:
// * - Generating tokens (for testing)
// * - Validating tokens
// *
// * In production, token generation would be part of your authentication service
// * (e.g., login endpoint that validates username/password)
// */
//@RestController
//@RequestMapping("/auth")
//public class AuthController {
//
//    @Autowired
//    private JwtTokenService jwtTokenService;
//
//    /**
//     * Generate a JWT token for a given username
//     *
//     * POST http://localhost:8080/auth/token
//     * Content-Type: application/json
//     * Body: { "username": "john" }
//     *
//     * Response:
//     * {
//     *   "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
//     *   "type": "Bearer",
//     *   "username": "john",
//     *   "expiresIn": 3600000
//     * }
//     *
//     * @param request Map containing "username"
//     * @return Token information
//     */
//    @PostMapping("/token")
//    public ResponseEntity<Map<String, Object>> generateToken(@RequestBody Map<String, String> request) {
//        String username = request.get("username");
//
//        // Validate username
//        if (username == null || username.trim().isEmpty()) {
//            Map<String, Object> errorResponse = new HashMap<>();
//            errorResponse.put("error", "Username is required");
//            return ResponseEntity.badRequest().body(errorResponse);
//        }
//
//        // Generate token
//        String token = jwtTokenService.generateToken(username);
//
//        // Build response
//        Map<String, Object> response = new HashMap<>();
//        response.put("token", token);
//        response.put("type", "Bearer");
//        response.put("username", username);
//        response.put("expiresIn", jwtTokenService.getExpirationTime());
//
//        return ResponseEntity.ok(response);
//    }
//
//    /**
//     * Validate a JWT token
//     *
//     * POST http://localhost:8080/auth/validate
//     * Content-Type: application/json
//     * Body: { "token": "eyJhbGciOiJIUzI1NiIs..." }
//     *
//     * Response:
//     * {
//     *   "valid": true,
//     *   "username": "john"
//     * }
//     *
//     * @param request Map containing "token"
//     * @return Validation result
//     */
//    @PostMapping("/validate")
//    public ResponseEntity<Map<String, Object>> validateToken(@RequestBody Map<String, String> request) {
//        String token = request.get("token");
//
//        if (token == null || token.trim().isEmpty()) {
//            Map<String, Object> errorResponse = new HashMap<>();
//            errorResponse.put("error", "Token is required");
//            return ResponseEntity.badRequest().body(errorResponse);
//        }
//
//        // Validate token
//        boolean isValid = jwtTokenService.validateToken(token);
//        String username = null;
//
//        if (isValid) {
//            username = jwtTokenService.getUsernameFromToken(token);
//        }
//
//        // Build response
//        Map<String, Object> response = new HashMap<>();
//        response.put("valid", isValid);
//        response.put("username", username);
//
//        return ResponseEntity.ok(response);
//    }
//
//    /**
//     * Example login endpoint (simplified)
//     *
//     * In production, this would:
//     * 1. Validate username/password against database
//     * 2. Check user status (active, banned, etc.)
//     * 3. Generate token only if credentials are valid
//     *
//     * POST http://localhost:8080/auth/login
//     * Body: { "username": "john", "password": "password123" }
//     */
//    @PostMapping("/login")
//    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> request) {
//        String username = request.get("username");
//        String password = request.get("password");
//
//        // TODO: Implement real authentication
//        // For demo, accept any username/password
//
//        if (username == null || username.trim().isEmpty()) {
//            Map<String, Object> errorResponse = new HashMap<>();
//            errorResponse.put("error", "Username is required");
//            return ResponseEntity.badRequest().body(errorResponse);
//        }
//
//        if (password == null || password.trim().isEmpty()) {
//            Map<String, Object> errorResponse = new HashMap<>();
//            errorResponse.put("error", "Password is required");
//            return ResponseEntity.badRequest().body(errorResponse);
//        }
//
//        // In production: validate credentials here
//        // if (!userService.validateCredentials(username, password)) {
//        //     return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//        //         .body(Map.of("error", "Invalid credentials"));
//        // }
//
//        // Generate token
//        String token = jwtTokenService.generateToken(username);
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("token", token);
//        response.put("type", "Bearer");
//        response.put("username", username);
//        response.put("expiresIn", jwtTokenService.getExpirationTime());
//
//        return ResponseEntity.ok(response);
//    }
//}
