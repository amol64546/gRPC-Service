//package com.example.grpc.interceptor;
//
//import io.grpc.*;
//import net.devh.boot.grpc.server.interceptor.GrpcGlobalServerInterceptor;
//import org.springframework.stereotype.Component;
//
//@Component
//@GrpcGlobalServerInterceptor
//public class GlobalExceptionInterceptor implements ServerInterceptor {
//
//    @Override
//    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
//            ServerCall<ReqT, RespT> call,
//            Metadata headers,
//            ServerCallHandler<ReqT, RespT> next) {
//
//        ServerCall.Listener<ReqT> delegate =
//                next.startCall(call, headers);
//
//        return new ForwardingServerCallListener
//                .SimpleForwardingServerCallListener<>(delegate) {
//
//            @Override
//            public void onHalfClose() {
//                try {
//                    super.onHalfClose();
//                } catch (IllegalArgumentException ex) {
//                    call.close(
//                            Status.INVALID_ARGUMENT
//                                    .withDescription(ex.getMessage()),
//                            new Metadata());
//                } catch (Exception ex) {
//                    call.close(
//                            Status.INTERNAL
//                                    .withDescription("Internal server error"),
//                            new Metadata());
//                }
//            }
//        };
//    }
//}
