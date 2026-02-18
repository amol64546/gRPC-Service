//package com.example.grpc.config;
//
//import com.example.grpc.interceptor.JwtAuthenticationInterceptor;
//import net.devh.boot.grpc.server.interceptor.GrpcGlobalServerInterceptor;
//import org.springframework.context.annotation.Configuration;
//
///**
// * gRPC Security Configuration
// *
// * This configuration class registers the JWT Authentication Interceptor
// * to be applied globally to ALL gRPC service methods.
// *
// * The @GrpcGlobalServerInterceptor annotation ensures that the interceptor
// * is automatically applied to every gRPC call without needing to annotate
// * individual services.
// */
//@Configuration
//public class GrpcSecurityConfig {
//
//    /**
//     * Register the JWT Authentication Interceptor as a global interceptor
//     *
//     * This means EVERY gRPC method will require a valid Bearer token.
//     *
//     * If you want to exclude certain methods from authentication,
//     * you can implement that logic inside the interceptor itself
//     * (e.g., check method name and skip validation for health checks)
//     *
//     * @return The JWT authentication interceptor instance
//     */
//    @GrpcGlobalServerInterceptor
//    public JwtAuthenticationInterceptor authenticationInterceptor() {
//        return new JwtAuthenticationInterceptor();
//    }
//}
