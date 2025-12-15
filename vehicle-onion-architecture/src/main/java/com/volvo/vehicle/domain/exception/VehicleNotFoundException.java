package com.volvo.vehicle.domain.exception;

import com.volvo.vehicle.domain.models.VehicleId;

public class VehicleNotFoundException extends RuntimeException {
  public VehicleNotFoundException(VehicleId vehicleId) {
    super("Vehicle not found: " + vehicleId);
  }
}
