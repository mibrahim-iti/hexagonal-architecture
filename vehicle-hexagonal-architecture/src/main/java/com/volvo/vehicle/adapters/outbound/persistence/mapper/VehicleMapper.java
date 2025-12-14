package com.volvo.vehicle.adapters.outbound.persistence.mapper;

import com.volvo.vehicle.adapters.outbound.persistence.entity.BodyType;
import com.volvo.vehicle.adapters.outbound.persistence.entity.Chassis;
import com.volvo.vehicle.adapters.outbound.persistence.entity.Make;
import com.volvo.vehicle.adapters.outbound.persistence.entity.VehicleEntity;
import com.volvo.vehicle.domain.model.Vehicle;
import com.volvo.vehicle.domain.model.VehicleMetadata;

public class VehicleMapper {
  private VehicleMapper() {
    throw new IllegalStateException();
  }

  public static Vehicle toVehicle(VehicleEntity vehicleEntity) {
    VehicleMetadata vehicleMetadata = new VehicleMetadata(
        vehicleEntity.getId(),
        vehicleEntity.getCreatedAt(),
        vehicleEntity.getUpdatedAt()
    );

    return Vehicle.reconstitute(
        com.volvo.vehicle.domain.model.objectvalue.Chassis.of(vehicleEntity.getChassis().value()),
        com.volvo.vehicle.domain.model.objectvalue.Make.of(vehicleEntity.getMake().value()),
        vehicleEntity.getModel(),
        com.volvo.vehicle.domain.model.objectvalue.BodyType.of(vehicleEntity.getBodyType().value()),
        vehicleEntity.isActive(),
        vehicleMetadata
    );
  }

  public static VehicleEntity toVehicleEntity(Vehicle vehicle) {
    return new VehicleEntity(
        Chassis.of(vehicle.getChassis().value()),
        Make.of(vehicle.getMake().value()),
        vehicle.getModel(),
        BodyType.of(vehicle.getBodyType().value()),
        vehicle.isActive()
    );
  }
}
