package com.volvo.vehicle.ports.in;

import com.volvo.vehicle.domain.model.VehicleId;

public interface VehicleActivationPort {
  void activateVehicle(VehicleId vehicleId);

  void deactivateVehicle(VehicleId vehicleId);
}
