package com.volvo.vehicle.adapters.outbound.persistence.entity;

import java.util.Arrays;

import com.volvo.vehicle.domain.util.Validate;

public record BodyType(String value) {
  public BodyType {
    Validate.notEmpty(value, "value");
    if (!isValidType(value.toUpperCase())) {
      throw new IllegalArgumentException("Invalid body type: " + value);
    }
  }

  public static BodyType of(String value) {
    return new BodyType(value.toUpperCase());
  }

  private boolean isValidType(String value) {
    return Arrays.stream(Type.values())
        .anyMatch(type -> type.name().equals(value));
  }

  public enum Type {
    CONVERTIBLE, COUPE, HATCHBACK, SEDAN, SUV, TRUCK, VAN
  }
}

