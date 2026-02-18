package com.example.grpc.service;

import com.example.grpc.proto.GreetingServiceGrpc;
import com.example.grpc.proto.HelloRequest;
import com.example.grpc.proto.HelloResponse;
import com.example.grpc.proto.PersonalizedRequest;
import io.grpc.Metadata;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;

@GrpcService
public class GreetingServiceImpl extends GreetingServiceGrpc.GreetingServiceImplBase {

  private static final Logger logger = LoggerFactory.getLogger(GreetingServiceImpl.class);

  @Override
  public void sayHello(HelloRequest request, StreamObserver<HelloResponse> responseObserver) {
    logger.info("Received greeting request for: {}", request.getName());

    if (request.getName().isBlank()) {
      throw new IllegalArgumentException("Name cannot be empty");
//            responseObserver.onError(
//              Status.INVALID_ARGUMENT
//                .withDescription("Invalid input")
//                .asRuntimeException()
//            );
    }

    String greeting = "Hello, " + request.getName() + "!";

    HelloResponse response = HelloResponse.newBuilder()
      .setMessage(greeting)
      .setTimestamp(Instant.now().getEpochSecond())
      .build();

    responseObserver.onNext(response);
    responseObserver.onCompleted();

    logger.info("Sent greeting response: {}", greeting);
  }

  @Override
  public void sayHelloPersonalized(PersonalizedRequest request,
                                   StreamObserver<HelloResponse> responseObserver) {
    logger.info("Received personalized greeting request for: {} {}",
      request.getFirstName(), request.getLastName());

    String title = request.getTitle().isEmpty() ? "" : request.getTitle() + " ";
    String greeting = String.format("Hello, %s%s %s! Welcome to our gRPC service.",
      title, request.getFirstName(), request.getLastName());

    HelloResponse response = HelloResponse.newBuilder()
      .setMessage(greeting)
      .setTimestamp(Instant.now().getEpochSecond())
      .build();

    responseObserver.onNext(response);
    responseObserver.onCompleted();

    logger.info("Sent personalized greeting response");
  }

  @Override
  public void sayHelloStream(HelloRequest request,
                             StreamObserver<HelloResponse> responseObserver) {
    logger.info("Received streaming greeting request for: {}", request.getName());

    // Send multiple greetings (server streaming example)
    String[] greetings = {
      "Hello, " + request.getName() + "!",
      "Welcome, " + request.getName() + "!",
      "Greetings, " + request.getName() + "!",
      "Nice to meet you, " + request.getName() + "!"
    };

    for (String greeting : greetings) {
      HelloResponse response = HelloResponse.newBuilder()
        .setMessage(greeting)
        .setTimestamp(Instant.now().getEpochSecond())
        .build();

      responseObserver.onNext(response);

      // Simulate some processing time
      try {
        Thread.sleep(500);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        logger.error("Streaming interrupted", e);
      }
    }

    responseObserver.onCompleted();
    logger.info("Completed streaming greetings");
  }
}
