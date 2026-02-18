
/*
 * Gaian Copyright
 * Copyright (C) : Gaian Solutions Ltd
 */
package com.example.grpc.model;

import com.fasterxml.jackson.annotation.JsonValue;

public enum HandlerType {

  API("API"),
  TERRAFORM("TERRAFORM"),
  SHELL("SHELL"),
  ANSIBLE("ANSIBLE"),
  PYTHON("PYTHON"),
  ML("ML"),
  INFRA("INFRA"),
  ETL_SOURCE("ETL_SOURCE"),
  ETL_TRANSFORM("ETL_TRANSFORM"),
  ETL_SINK("ETL_SINK"),
  LLM("LLM");

  private final String value;

  HandlerType(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }
}