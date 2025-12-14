package com.volvo.vehicle.domain.service;

import com.volvo.vehicle.domain.exception.VehicleNotFoundException;
import com.volvo.vehicle.domain.model.Vehicle;
import com.volvo.vehicle.domain.model.VehicleId;
import com.volvo.vehicle.domain.util.Validate;
import com.volvo.vehicle.ports.in.VehicleCommandPort;
import com.volvo.vehicle.ports.out.VehicleRepositoryCommandPort;
import com.volvo.vehicle.ports.out.VehicleRepositoryQueryPort;

public class VehicleCommandService implements VehicleCommandPort {
  private final VehicleRepositoryCommandPort vehicleRepositoryCommand;
  private final VehicleRepositoryQueryPort vehicleRepositoryQuery;

  public VehicleCommandService(VehicleRepositoryCommandPort vehicleRepositoryCommand, VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    this.vehicleRepositoryCommand = vehicleRepositoryCommand;
    this.vehicleRepositoryQuery = vehicleRepositoryQuery;
  }

  @Override
  public VehicleId createVehicle(Vehicle vehicle) {
    Validate.notNull(vehicle, "vehicle");

    return vehicleRepositoryCommand.save(vehicle);
  }

  @Override
  public void deleteVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, "VehicleId");

    vehicleRepositoryCommand.delete(vehicleId);
  }

  @Override
  public void updateVehicle(VehicleId vehicleId, Vehicle vehicle) {
    Validate.notNull(vehicleId, "VehicleId");
    Validate.notNull(vehicle, "vehicle");

    Vehicle existingVehicle = vehicleRepositoryQuery.findById(vehicleId)
        .orElseThrow(() -> new VehicleNotFoundException(vehicleId));

    existingVehicle.updateDetails(vehicle.getBodyType(), vehicle.getMake(), vehicle.getModel());

    vehicleRepositoryCommand.save(existingVehicle);
  }
}
