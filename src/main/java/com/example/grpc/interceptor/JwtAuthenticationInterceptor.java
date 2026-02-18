//package com.example.grpc.interceptor;
//
//import com.example.grpc.service.JwtTokenService;
//import com.example.grpc.utils.Constants;
//import io.grpc.*;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
///**
// * gRPC Server Interceptor for JWT Bearer Token Authentication
// *
// * This interceptor:
// * 1. Intercepts ALL incoming gRPC requests
// * 2. Extracts the "authorization" header
// * 3. Validates the Bearer token format
// * 4. Verifies the JWT token (signature, expiration, etc.)
// * 5. Either allows the request to proceed or returns UNAUTHENTICATED error
// */
//@Component
//public class JwtAuthenticationInterceptor implements ServerInterceptor {
//
//  private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationInterceptor.class);
//
//  // Header name for authorization
//  private static final String AUTHORIZATION_HEADER = "authorization";
//
//  // Bearer token prefix
//  private static final String BEARER_PREFIX = "Bearer ";
//
//  // Metadata key for extracting authorization header
//  private static final Metadata.Key<String> AUTHORIZATION_METADATA_KEY =
//    Metadata.Key.of(AUTHORIZATION_HEADER, Metadata.ASCII_STRING_MARSHALLER);
//
//  @Autowired
//  private JwtTokenService jwtTokenService;
//
//  /**
//   * Intercepts every gRPC call to validate authentication
//   *
//   * @param call The server call being intercepted
//   * @param headers The metadata (headers) sent by the client
//   * @param next The handler to continue the call if authentication succeeds
//   * @return Listener for the call (empty listener if authentication fails)
//   */
//  @Override
//  public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
//    ServerCall<ReqT, RespT> call,
//    Metadata headers,
//    ServerCallHandler<ReqT, RespT> next) {
//
//    // Get the method name being called
//    String methodName = call.getMethodDescriptor().getFullMethodName();
//    logger.info("Intercepting gRPC call to method: {}", methodName);
//
//    // STEP 1: Extract "authorization" header from metadata
//    String authorizationHeader = headers.get(AUTHORIZATION_METADATA_KEY);
//
//    // Log the received header (mask the actual token for security)
//    if (authorizationHeader != null) {
//      logger.debug("Authorization header received: {}...",
//        authorizationHeader.substring(0, Math.min(20, authorizationHeader.length())));
//    } else {
//      logger.warn("No authorization header found in request to: {}", methodName);
//    }
//
//    // STEP 2: Check if authorization header exists
//    if (authorizationHeader == null || authorizationHeader.isEmpty()) {
//      logger.error("Authentication failed: Missing authorization header for method: {}", methodName);
//
//      // Close the call with UNAUTHENTICATED status
//      call.close(
//        Status.UNAUTHENTICATED
//          .withDescription("Missing authorization header. Please provide a Bearer token."),
//        new Metadata()
//      );
//
//      // Return empty listener (request is rejected)
//      return new ServerCall.Listener<ReqT>() {};
//    }
//
//    // STEP 3: Validate Bearer token format
//    if (!authorizationHeader.startsWith(BEARER_PREFIX)) {
//      logger.error("Authentication failed: Invalid authorization header format for method: {}", methodName);
//
//      call.close(
//        Status.UNAUTHENTICATED
//          .withDescription("Invalid authorization header format. Expected: Bearer <token>"),
//        new Metadata()
//      );
//
//      return new ServerCall.Listener<ReqT>() {};
//    }
//
//    // STEP 4: Extract the actual token (remove "Bearer " prefix)
//    String token = authorizationHeader.substring(BEARER_PREFIX.length()).trim();
//
//    if (token.isEmpty()) {
//      logger.error("Authentication failed: Empty token for method: {}", methodName);
//
//      call.close(
//        Status.UNAUTHENTICATED
//          .withDescription("Empty token. Please provide a valid Bearer token."),
//        new Metadata()
//      );
//
//      return new ServerCall.Listener<ReqT>() {};
//    }
//
//    logger.debug("Extracted token: {}...", token.substring(0, Math.min(15, token.length())));
//
//    // STEP 5: Verify JWT token (signature, expiration, format)
//    boolean isValidToken = jwtTokenService.validateToken(token);
//
//    if (!isValidToken) {
//      logger.error("Authentication failed: Invalid or expired token for method: {}", methodName);
//
//      call.close(
//        Status.UNAUTHENTICATED
//          .withDescription("Invalid or expired token. Please authenticate again."),
//        new Metadata()
//      );
//
//      return new ServerCall.Listener<ReqT>() {};
//    }
//
//    // STEP 6: Extract user information from token
//    String username = jwtTokenService.getUsernameFromToken(token);
//
//    if (username == null || username.isEmpty()) {
//      logger.error("Authentication failed: Unable to extract username from token for method: {}", methodName);
//
//      call.close(
//        Status.UNAUTHENTICATED
//          .withDescription("Invalid token: Unable to extract user information."),
//        new Metadata()
//      );
//
//      return new ServerCall.Listener<ReqT>() {};
//    }
//
//    logger.info("Authentication successful for user: '{}' calling method: {}", username, methodName);
//
//    // STEP 7: Add username to gRPC Context (so service methods can access it)
//    Context context = Context.current().withValue(Constants.USER_CONTEXT_KEY, username);
//
//    // STEP 8: Authentication successful - proceed with the call
//    // Use Contexts.interceptCall to attach the context with user information
//    return Contexts.interceptCall(context, call, headers, next);
//  }
//}
