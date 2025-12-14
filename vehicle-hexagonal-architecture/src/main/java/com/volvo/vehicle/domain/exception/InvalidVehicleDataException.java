package com.volvo.vehicle.domain.exception;

public class InvalidVehicleDataException extends RuntimeException {
  public InvalidVehicleDataException(String message) {
    super(message);
  }
}
