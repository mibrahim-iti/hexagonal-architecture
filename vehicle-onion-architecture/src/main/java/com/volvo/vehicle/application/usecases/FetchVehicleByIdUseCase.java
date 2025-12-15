package com.volvo.vehicle.application.usecases;

import com.volvo.vehicle.application.dtos.response.VehicleInfoResponse;
import com.volvo.vehicle.application.mappers.ResponseMapper;
import com.volvo.vehicle.domain.exception.VehicleNotFoundException;
import com.volvo.vehicle.domain.models.VehicleId;
import com.volvo.vehicle.domain.repositories.VehicleRepository;
import com.volvo.vehicle.domain.services.VehicleService;

public class FetchVehicleByIdUseCase {
  private final VehicleRepository vehicleRepository;
  private final VehicleService vehicleService;

  public FetchVehicleByIdUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    this.vehicleRepository = vehicleRepository;
    this.vehicleService = vehicleService;
  }

  public VehicleInfoResponse fetch(VehicleId vehicleId) {
    vehicleService.validate(vehicleId);

    return vehicleRepository.findById(vehicleId)
        .map(ResponseMapper::toVehicleResponse)
        .orElseThrow(() -> new VehicleNotFoundException(vehicleId));
  }
}
