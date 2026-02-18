package com.example.grpc.utils;

import io.grpc.Context;

/**
 * Constants used across the gRPC security implementation
 */
public class Constants {
    
    /**
     * Context key for storing the authenticated username
     * 
     * After successful authentication, the username is stored in the gRPC Context
     * and can be retrieved in any service method using:
     * 
     * String username = Constants.USER_CONTEXT_KEY.get();
     */
    public static final Context.Key<String> USER_CONTEXT_KEY = Context.key("username");
    
    /**
     * Context key for storing user roles (optional)
     * 
     * If you implement role-based authorization, you can use this to store roles:
     * List<String> roles = Constants.USER_ROLES_KEY.get();
     */
    public static final Context.Key<String> USER_ROLES_KEY = Context.key("roles");
    
    // Private constructor to prevent instantiation
    private Constants() {
        throw new AssertionError("Cannot instantiate constants class");
    }
}
