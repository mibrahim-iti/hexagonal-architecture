package com.volvo.vehicle.ports.out;

import com.volvo.vehicle.domain.model.Vehicle;
import com.volvo.vehicle.domain.model.VehicleId;

public interface VehicleRepositoryCommandPort {
  void delete(VehicleId id);

  VehicleId save(Vehicle vehicle);
}
