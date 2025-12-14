package com.volvo.vehicle.ports.in;

import java.util.Optional;

import com.volvo.vehicle.domain.model.Vehicle;
import com.volvo.vehicle.domain.model.VehicleId;
import com.volvo.vehicle.domain.model.objectvalue.PagedResult;

public interface VehicleQueryPort {
  Optional<Vehicle> getVehicle(VehicleId vehicleId);

  PagedResult<Vehicle> listVehicles(int page, int pageSize);
}
