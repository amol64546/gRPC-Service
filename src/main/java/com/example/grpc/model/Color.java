//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.example.grpc.model;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Color {
  RED("RED"),
  GREEN("GREEN"),
  BLUE("BLUE"),
  YELLOW("YELLOW"),
  ORANGE("ORANGE"),
  PURPLE("PURPLE"),
  PINK("PINK"),
  WHITE("WHITE"),
  BLACK("BLACK");

  private String value;

  private Color(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return this.value;
  }
}
