package com.volvo.vehicle.application.usecases;

import com.volvo.vehicle.domain.exception.VehicleNotFoundException;
import com.volvo.vehicle.domain.models.Vehicle;
import com.volvo.vehicle.domain.models.VehicleId;
import com.volvo.vehicle.domain.repositories.VehicleRepository;
import com.volvo.vehicle.domain.services.VehicleService;

public class UpdateVehicleUseCase {
  private final VehicleRepository vehicleRepository;
  private final VehicleService vehicleService;

  public UpdateVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    this.vehicleRepository = vehicleRepository;
    this.vehicleService = vehicleService;
  }

  public void update(VehicleId vehicleId, Vehicle vehicle) {
    vehicleService.validate(vehicleId);
    vehicleService.validate(vehicle);

    Vehicle existingVehicle = vehicleRepository.findById(vehicleId)
        .orElseThrow(() -> new VehicleNotFoundException(vehicleId));

    existingVehicle.updateDetails(vehicle.getBodyType(), vehicle.getMake(), vehicle.getModel());

    vehicleRepository.save(existingVehicle);
  }
}
