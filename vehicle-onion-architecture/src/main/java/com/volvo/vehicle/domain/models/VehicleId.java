package com.volvo.vehicle.domain.models;

import java.util.UUID;
import java.util.regex.Pattern;

import com.volvo.vehicle.domain.util.Validate;

public record VehicleId(UUID value) {
  private static final Pattern UUID_PATTERN = Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

  public VehicleId {
    Validate.notNull(value, "value");
  }

  public static VehicleId of(String value) {
    Validate.notEmpty(value, "value");

    if (!UUID_PATTERN.matcher(value).matches()) {
      throw new IllegalArgumentException("Invalid UUID format: " + value);
    }

    return new VehicleId(UUID.fromString(value));
  }

  @Override
  public String toString() {
    return value.toString();
  }
}
