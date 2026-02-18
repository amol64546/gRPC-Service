//package com.example.grpc.service;
//
//import io.jsonwebtoken.*;
//import io.jsonwebtoken.security.Keys;
//import io.jsonwebtoken.security.SignatureException;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//import java.util.Date;
//
///**
// * Service for generating and validating JWT tokens
// *
// * Dependencies required in pom.xml:
// * <dependency>
// *     <groupId>io.jsonwebtoken</groupId>
// *     <artifactId>jjwt-api</artifactId>
// *     <version>0.12.3</version>
// * </dependency>
// * <dependency>
// *     <groupId>io.jsonwebtoken</groupId>
// *     <artifactId>jjwt-impl</artifactId>
// *     <version>0.12.3</version>
// *     <scope>runtime</scope>
// * </dependency>
// * <dependency>
// *     <groupId>io.jsonwebtoken</groupId>
// *     <artifactId>jjwt-jackson</artifactId>
// *     <version>0.12.3</version>
// *     <scope>runtime</scope>
// * </dependency>
// */
//@Service
//public class JwtTokenService {
//
//    private static final Logger logger = LoggerFactory.getLogger(JwtTokenService.class);
//
//    // Secret key for signing JWT tokens (load from application.yml)
//    // In production, use environment variable: ${JWT_SECRET}
//    @Value("${jwt.secret:MySecretKeyForJWTTokenGenerationAndValidation1234567890}")
//    private String secretKey;
//
//    // Token expiration time in milliseconds (default: 1 hour)
//    @Value("${jwt.expiration:3600000}")
//    private long expirationTime;
//
//    /**
//     * Generate a JWT token for a given username
//     *
//     * Token contains:
//     * - subject: username
//     * - issuedAt: current timestamp
//     * - expiration: current timestamp + expiration time
//     * - signature: HMAC SHA-256 with secret key
//     *
//     * @param username The username to include in the token
//     * @return JWT token as a String
//     */
//    public String generateToken(String username) {
//        Date now = new Date();
//        Date expiryDate = new Date(now.getTime() + expirationTime);
//
//        // Create secret key from configured string
//        SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
//
//        String token = Jwts.builder()
//                .subject(username)                    // Username
//                .issuedAt(now)                        // Issue time
//                .expiration(expiryDate)               // Expiration time
//                .signWith(key)                        // Sign with secret key
//                .compact();
//
//        logger.info("Generated JWT token for user: {} (expires in {} ms)", username, expirationTime);
//        return token;
//    }
//
//    /**
//     * Validate a JWT token
//     *
//     * Checks:
//     * - Token signature is valid (signed with correct secret key)
//     * - Token is not expired
//     * - Token format is valid
//     *
//     * @param token The JWT token to validate
//     * @return true if token is valid, false otherwise
//     */
//    public boolean validateToken(String token) {
//        try {
//            // Create secret key
//            SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
//
//            // Parse and verify the token
//            Jwts.parser()
//                    .verifyWith(key)                  // Verify signature
//                    .build()
//                    .parseSignedClaims(token);        // Parse claims
//
//            logger.debug("Token validation successful");
//            return true;
//
//        } catch (ExpiredJwtException e) {
//            // Token has expired
//            logger.warn("Token validation failed: Token expired at {}", e.getClaims().getExpiration());
//            return false;
//
//        } catch (UnsupportedJwtException e) {
//            // JWT token format is not supported
//            logger.warn("Token validation failed: Unsupported JWT format - {}", e.getMessage());
//            return false;
//
//        } catch (MalformedJwtException e) {
//            // JWT token is malformed (invalid format)
//            logger.warn("Token validation failed: Malformed JWT token - {}", e.getMessage());
//            return false;
//
//        } catch (SignatureException e) {
//            // JWT signature validation failed (wrong secret key or tampered token)
//            logger.warn("Token validation failed: Invalid signature - {}", e.getMessage());
//            return false;
//
//        } catch (IllegalArgumentException e) {
//            // JWT claims string is empty
//            logger.warn("Token validation failed: Empty claims - {}", e.getMessage());
//            return false;
//
//        } catch (Exception e) {
//            // Any other exception
//            logger.error("Token validation failed with unexpected error: {}", e.getMessage(), e);
//            return false;
//        }
//    }
//
//    /**
//     * Extract username from JWT token
//     *
//     * @param token The JWT token
//     * @return Username (subject) from token, or null if extraction fails
//     */
//    public String getUsernameFromToken(String token) {
//        try {
//            SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
//
//            Claims claims = Jwts.parser()
//                    .verifyWith(key)
//                    .build()
//                    .parseSignedClaims(token)
//                    .getPayload();
//
//            String username = claims.getSubject();
//            logger.debug("Extracted username from token: {}", username);
//            return username;
//
//        } catch (Exception e) {
//            logger.error("Error extracting username from token: {}", e.getMessage());
//            return null;
//        }
//    }
//
//    /**
//     * Check if token is expired
//     *
//     * @param token The JWT token
//     * @return true if token is expired, false otherwise
//     */
//    public boolean isTokenExpired(String token) {
//        try {
//            SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
//
//            Claims claims = Jwts.parser()
//                    .verifyWith(key)
//                    .build()
//                    .parseSignedClaims(token)
//                    .getPayload();
//
//            Date expiration = claims.getExpiration();
//            boolean expired = expiration.before(new Date());
//
//            logger.debug("Token expiration check: expired={}, expirationDate={}", expired, expiration);
//            return expired;
//
//        } catch (Exception e) {
//            logger.error("Error checking token expiration: {}", e.getMessage());
//            return true; // Treat as expired if we can't check
//        }
//    }
//
//    /**
//     * Get token expiration time
//     *
//     * @return Expiration time in milliseconds
//     */
//    public long getExpirationTime() {
//        return expirationTime;
//    }
//}
