package com.volvo.vehicle.adapters.outbound.persistence.entity;

import java.util.regex.Pattern;

import jakarta.persistence.Embeddable;

import com.volvo.vehicle.domain.util.Validate;

@Embeddable
public record Chassis(String value) {
  private static final Pattern CHASSIS_PATTERN = Pattern.compile("^[A-Z0-9]{17}$");

  public Chassis {
    Validate.notEmpty(value, "value");
    validateChassisFormat(value);
  }

  public static Chassis of(String value) {
    return new Chassis(value.toUpperCase().trim());
  }

  private static void validateChassisFormat(String chassis) {
    if (!CHASSIS_PATTERN.matcher(chassis).matches()) {
      throw new IllegalArgumentException("Chassis must be 17 alphanumeric characters");
    }
  }
}
