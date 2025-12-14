package com.volvo.vehicle.ports.out;

import java.util.List;
import java.util.Optional;

import com.volvo.vehicle.domain.model.Vehicle;
import com.volvo.vehicle.domain.model.VehicleId;

public interface VehicleRepositoryQueryPort {
  long count();

  List<Vehicle> findAll(int page, int size);

  Optional<Vehicle> findById(VehicleId id);
}
