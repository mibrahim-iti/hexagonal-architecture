package com.volvo.vehicle.model.dto;

import com.volvo.vehicle.model.domain.Vehicle;
import com.volvo.vehicle.model.domain.VehicleId;
import com.volvo.vehicle.util.Validate;

public record PersistedVehicle(VehicleId vehicleId, VehicleInfo vehicleInfo) {
  public PersistedVehicle {
    Validate.notNull(vehicleId, "vehicleId");
    Validate.notNull(vehicleInfo, "vehicleDto");
  }

  public static PersistedVehicle from(Vehicle vehicle) {
    return new PersistedVehicle(VehicleId.of(vehicle.getId()), createVehicleDto(vehicle));
  }

  private static VehicleInfo createVehicleDto(Vehicle vehicle) {
    return new VehicleInfo(
        vehicle.isActive(),
        vehicle.getBodyType(),
        vehicle.getChassis(),
        vehicle.getMake(),
        vehicle.getModel()
    );
  }
}
