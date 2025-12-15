package com.volvo.vehicle.domain.services;

import com.volvo.vehicle.domain.exception.InvalidVehicleDataException;
import com.volvo.vehicle.domain.models.Vehicle;
import com.volvo.vehicle.domain.models.VehicleId;
import com.volvo.vehicle.domain.util.Validate;

public class VehicleService {
  // Validate business rule, example: Vehicle must have a make and body type
  public void validate(Vehicle vehicle) {
    Validate.notNull(vehicle, "vehicle");

    if (vehicle.getMake() == null) {
      throw new InvalidVehicleDataException("Vehicle make is required");
    }

    if (vehicle.getBodyType() == null) {
      throw new InvalidVehicleDataException("BodyType cannot be null");
    }
  }

  public void validate(VehicleId vehicleId) {
    Validate.notNull(vehicleId, "VehicleId");
  }
}
