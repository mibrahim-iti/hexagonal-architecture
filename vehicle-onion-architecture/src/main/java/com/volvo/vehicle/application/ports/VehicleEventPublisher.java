package com.volvo.vehicle.application.ports;

import com.volvo.vehicle.domain.models.Vehicle;

public interface VehicleEventPublisher {
  void vehicleCreated(Vehicle vehicle);
  void vehicleUpdated(Vehicle vehicle);
  void vehicleDeleted(Vehicle vehicle);
}
