package com.example.grpc.client;

import com.example.grpc.proto.GreetingServiceGrpc;
import com.example.grpc.proto.HelloRequest;
import com.example.grpc.proto.HelloResponse;
import com.example.grpc.proto.PersonalizedRequest;
import io.grpc.CallCredentials;
import io.grpc.Metadata;
import jakarta.servlet.http.HttpServletRequest;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

import java.util.concurrent.Executor;

@Service
public class GreetingClient {

    @GrpcClient("greeting-service")
    private GreetingServiceGrpc.GreetingServiceBlockingStub greetingStub;

    public String sendGreeting(String name, HttpServletRequest httpServletRequest) {
        System.out.println(httpServletRequest.getHeader("Authorization").substring(7));
        HelloRequest request = HelloRequest.newBuilder()
                .setName(name)
                .build();

        // ✅ Create authenticated stub
        GreetingServiceGrpc.GreetingServiceBlockingStub authenticatedStub =
          greetingStub.withCallCredentials(new BearerTokenCallCredentials(httpServletRequest.getHeader("Authorization").substring(7)));


        HelloResponse response = authenticatedStub.sayHello(request);
        return response.getMessage();
    }


    // Add this helper class
    static class BearerTokenCallCredentials extends CallCredentials {
        private final String token;

        public BearerTokenCallCredentials(String token) {
            this.token = token;
        }

        @Override
        public void applyRequestMetadata(RequestInfo requestInfo,
                                         Executor appExecutor,
                                         CallCredentials.MetadataApplier applier) {
            appExecutor.execute(() -> {
                Metadata headers = new Metadata();
                headers.put(
                  Metadata.Key.of("authorization", Metadata.ASCII_STRING_MARSHALLER),
                  "Bearer " + token
                );
                applier.apply(headers);
            });
        }

        @Override
        public void thisUsesUnstableApi() {}
    }
    public String sendPersonalizedGreeting(String firstName, String lastName, String title,
                                           HttpServletRequest httpServletRequest) {
        PersonalizedRequest request = PersonalizedRequest.newBuilder()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setTitle(title)
                .build();

        HelloResponse response = greetingStub.sayHelloPersonalized(request);
        return response.getMessage();
    }
}
