//package com.example.grpc.config;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.hubspot.jackson.datatype.protobuf.ProtobufModule;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class Config {
//
//  @Bean
//  public ObjectMapper objectMapper() {
//    return new ObjectMapper()
//      .registerModule(new ProtobufModule()); // handles proto ↔ Jackson natively
//  }
//
//
//}
