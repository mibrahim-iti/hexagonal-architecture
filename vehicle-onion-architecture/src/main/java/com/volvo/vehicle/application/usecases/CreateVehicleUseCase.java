package com.volvo.vehicle.application.usecases;

import com.volvo.vehicle.domain.models.Vehicle;
import com.volvo.vehicle.domain.models.VehicleId;
import com.volvo.vehicle.domain.repositories.VehicleRepository;
import com.volvo.vehicle.domain.services.VehicleService;
import com.volvo.vehicle.domain.util.Validate;

public class CreateVehicleUseCase {
  private final VehicleRepository vehicleRepository;
  private final VehicleService vehicleService;

  public CreateVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    this.vehicleRepository = vehicleRepository;
    this.vehicleService = vehicleService;
  }

  public VehicleId create(Vehicle vehicle) {
    Validate.notNull(vehicle, "vehicle");
    vehicleService.validate(vehicle);

    return vehicleRepository.save(vehicle);
  }
}
