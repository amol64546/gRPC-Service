package com.example.grpc.service;

import com.aidtaas.mobius.service.grpc.BrickDto;
import com.aidtaas.mobius.service.grpc.BrickServiceGrpc;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;


@GrpcService
@Slf4j
public class BrickServiceImpl extends BrickServiceGrpc.BrickServiceImplBase {

  @Override
  public void saveBrick(BrickDto request, StreamObserver<BrickDto> responseObserver) {
    log.info("Received saveBrick request: {}", request);

    BrickDto response = BrickDto.newBuilder()
        .build();

    responseObserver.onNext(response);
    responseObserver.onCompleted();
  }
}
