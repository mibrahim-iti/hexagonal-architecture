package com.volvo.vehicle.ports.in;

import com.volvo.vehicle.domain.model.Vehicle;
import com.volvo.vehicle.domain.model.VehicleId;

public interface VehicleCommandPort {
  VehicleId createVehicle(Vehicle vehicle);

  void deleteVehicle(VehicleId vehicleId);

  void updateVehicle(VehicleId vehicleId, Vehicle vehicle);
}
