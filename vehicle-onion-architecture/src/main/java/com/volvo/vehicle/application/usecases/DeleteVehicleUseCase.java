package com.volvo.vehicle.application.usecases;

import com.volvo.vehicle.domain.models.VehicleId;
import com.volvo.vehicle.domain.repositories.VehicleRepository;
import com.volvo.vehicle.domain.services.VehicleService;

public class DeleteVehicleUseCase {
  private final VehicleRepository vehicleRepository;
  private final VehicleService vehicleService;

  public DeleteVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    this.vehicleRepository = vehicleRepository;
    this.vehicleService = vehicleService;
  }

  public void delete(VehicleId vehicleId) {
    vehicleService.validate(vehicleId);

    vehicleRepository.delete(vehicleId);
  }
}
