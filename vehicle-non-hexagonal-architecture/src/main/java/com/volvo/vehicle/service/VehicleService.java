package com.volvo.vehicle.service;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.volvo.vehicle.model.domain.Vehicle;
import com.volvo.vehicle.model.domain.VehicleId;
import com.volvo.vehicle.model.dto.PersistedVehicle;
import com.volvo.vehicle.model.dto.VehicleInfo;
import com.volvo.vehicle.repository.VehicleRepository;
import com.volvo.vehicle.util.Validate;

@Service
public class VehicleService {
  private static final String VEHICLE_ID = "vehicleId";
  private static final Logger logger = LoggerFactory.getLogger(VehicleService.class);

  private final VehicleRepository vehicleRepository;

  public VehicleService(VehicleRepository vehicleRepository) {
    this.vehicleRepository = vehicleRepository;
  }

  public String createVehicle(VehicleInfo vehicleInfo) {
    Validate.notNull(vehicleInfo, "vehicleDto");

    return vehicleRepository.save(vehicleInfo.toVehicle()).getId();
  }

  public void deleteVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, VEHICLE_ID);

    vehicleRepository.deleteById(vehicleId.toString());
  }

  public Optional<VehicleInfo> getVehicle(VehicleId vehicleId) {
    Validate.notNull(vehicleId, VEHICLE_ID);

    try {
      Vehicle reference = vehicleRepository.getReferenceById(vehicleId.toString());

      return Optional.of(reference.toVehicleData().vehicleInfo());
    } catch (EntityNotFoundException exception) {
      logger.debug("Vehicle not found by id {}", vehicleId, exception);

      return Optional.empty();
    }
  }

  public List<PersistedVehicle> listVehicles(int page, int pageSize) {
    Pageable pageable = Pageable.ofSize(pageSize).withPage(page);

    return vehicleRepository.findAll(pageable).stream().map(Vehicle::toVehicleData).toList();
  }

  public void updateVehicle(VehicleId vehicleId, VehicleInfo vehicleInfo) {
    Validate.notNull(vehicleId, VEHICLE_ID);
    Validate.notNull(vehicleInfo, "vehicleDto");

    Vehicle vehicle = vehicleRepository.getReferenceById(vehicleId.toString());
    vehicle.updateDetails(vehicleInfo.bodyType(), vehicleInfo.make(), vehicleInfo.model());
    vehicle.setActive(vehicleInfo.active());

    vehicleRepository.save(vehicle);
  }
}
