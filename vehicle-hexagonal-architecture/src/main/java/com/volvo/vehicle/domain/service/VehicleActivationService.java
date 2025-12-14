package com.volvo.vehicle.domain.service;

import com.volvo.vehicle.domain.exception.VehicleNotFoundException;
import com.volvo.vehicle.domain.model.Vehicle;
import com.volvo.vehicle.domain.model.VehicleId;
import com.volvo.vehicle.domain.util.Validate;
import com.volvo.vehicle.ports.in.VehicleActivationPort;
import com.volvo.vehicle.ports.out.VehicleRepositoryCommandPort;
import com.volvo.vehicle.ports.out.VehicleRepositoryQueryPort;

public class VehicleActivationService implements VehicleActivationPort {
  private final VehicleRepositoryCommandPort vehicleRepositoryCommand;
  private final VehicleRepositoryQueryPort vehicleRepositoryQuery;

  public VehicleActivationService(VehicleRepositoryCommandPort vehicleRepositoryCommand, VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    this.vehicleRepositoryCommand = vehicleRepositoryCommand;
    this.vehicleRepositoryQuery = vehicleRepositoryQuery;
  }

  @Override
  public void activateVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, "VehicleId");
    
    Vehicle vehicle = vehicleRepositoryQuery.findById(vehicleId)
        .orElseThrow(() -> new VehicleNotFoundException(vehicleId));

    vehicle.activate();
    vehicleRepositoryCommand.save(vehicle);
  }

  @Override
  public void deactivateVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, "VehicleId");

    Vehicle vehicle = vehicleRepositoryQuery.findById(vehicleId)
        .orElseThrow(() -> new VehicleNotFoundException(vehicleId));

    vehicle.deactivate();
    vehicleRepositoryCommand.save(vehicle);
  }
}
