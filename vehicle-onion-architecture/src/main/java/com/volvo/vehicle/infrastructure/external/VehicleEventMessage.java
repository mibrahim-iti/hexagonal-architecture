package com.volvo.vehicle.infrastructure.external;

import java.time.Year;

import com.volvo.vehicle.domain.models.Vehicle;
import com.volvo.vehicle.domain.models.VehicleId;
import com.volvo.vehicle.domain.models.objectvalue.BodyType;
import com.volvo.vehicle.domain.models.objectvalue.Chassis;
import com.volvo.vehicle.domain.models.objectvalue.Make;

public record VehicleEventMessage(VehicleId vehicleId, Chassis chassis, Make make, Year model, BodyType bodyType, boolean active, EventAction action) {
  public static VehicleEventMessage fromVehicle(Vehicle vehicle, EventAction action) {
    return new VehicleEventMessage(
        VehicleId.of(vehicle.getId()),
        vehicle.getChassis(),
        vehicle.getMake(),
        vehicle.getModel(),
        vehicle.getBodyType(),
        vehicle.isActive(),
        action
    );
  }
}
