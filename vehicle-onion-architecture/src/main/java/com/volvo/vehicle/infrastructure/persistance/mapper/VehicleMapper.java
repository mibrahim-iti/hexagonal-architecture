package com.volvo.vehicle.infrastructure.persistance.mapper;

import com.volvo.vehicle.domain.models.Vehicle;
import com.volvo.vehicle.domain.models.VehicleMetadata;
import com.volvo.vehicle.domain.models.objectvalue.BodyType;
import com.volvo.vehicle.domain.models.objectvalue.Chassis;
import com.volvo.vehicle.domain.models.objectvalue.Make;
import com.volvo.vehicle.infrastructure.persistance.entity.VehicleEntity;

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
        Chassis.of(vehicleEntity.getChassis().value()),
        Make.of(vehicleEntity.getMake().value()),
        vehicleEntity.getModel(),
        BodyType.of(vehicleEntity.getBodyType().value()),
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
