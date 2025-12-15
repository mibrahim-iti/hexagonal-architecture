package com.volvo.vehicle.domain.util;

public final class Validate {
  private static final String MUST_BE_POSITIVE = " must be positive: ";
  private static final String MUST_NOT_BE_EMPTY = " must not be empty";
  private static final String MUST_NOT_BE_NEGATIVE = " must not be negative: ";

  private Validate() {
    throw new IllegalStateException();
  }

  /**
   * @throws IllegalArgumentException if {@code value} is less than or equal to zero.
   */
  public static void isPositive(long value, String variableName) {
    if (value <= 0L) {
      throw new IllegalArgumentException(variableName + MUST_BE_POSITIVE + value);
    }
  }

  public static void notEmpty(String value, String variableName) {
    notNull(value, variableName);

    if (value.isEmpty()) {
      throw new IllegalArgumentException(variableName + MUST_NOT_BE_EMPTY);
    }
  }

  /**
   * @throws IllegalArgumentException if {@code value} is less than zero.
   */
  public static void notNegative(int value, String variableName) {
    if (value < 0) {
      throw new IllegalArgumentException(variableName + MUST_NOT_BE_NEGATIVE + value);
    }
  }

  public static void notNull(Object object, String variableName) {
    if (object == null) {
      throw new IllegalArgumentException(variableName + " must not be null");
    }
  }

}
