package com.volvo.vehicle.application.usecases;

import java.util.List;

import com.volvo.vehicle.application.dtos.response.PagedVehicleResponse;
import com.volvo.vehicle.application.mappers.ResponseMapper;
import com.volvo.vehicle.domain.models.Vehicle;
import com.volvo.vehicle.domain.models.objectvalue.PagedResult;
import com.volvo.vehicle.domain.repositories.VehicleRepository;
import com.volvo.vehicle.domain.util.Validate;

public class FetchPagedVehiclesUseCase {
  private final VehicleRepository vehicleRepository;

  public FetchPagedVehiclesUseCase(VehicleRepository vehicleRepository) {
    this.vehicleRepository = vehicleRepository;
  }

  public PagedVehicleResponse fetch(int page, int pageSize) {
    Validate.notNegative(page, "Page");
    Validate.isPositive(pageSize, "pageSize");

    List<Vehicle> vehicles = vehicleRepository.findAll(page, pageSize);
    long totalCount = vehicleRepository.count();

    return ResponseMapper.toPagedVehicleResponse(new PagedResult<>(vehicles, page, pageSize, totalCount));
  }
}
