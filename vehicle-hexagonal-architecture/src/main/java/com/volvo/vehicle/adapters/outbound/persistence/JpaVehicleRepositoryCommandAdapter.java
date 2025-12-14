package com.volvo.vehicle.adapters.outbound.persistence;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.volvo.vehicle.adapters.outbound.persistence.entity.VehicleEntity;
import com.volvo.vehicle.domain.model.Vehicle;
import com.volvo.vehicle.domain.model.VehicleId;
import com.volvo.vehicle.ports.out.VehicleRepositoryCommandPort;

@Component
@Transactional
public class JpaVehicleRepositoryCommandAdapter implements VehicleRepositoryCommandPort {
  private final SpringJpaVehicleRepository jpaVehicleRepository;

  public JpaVehicleRepositoryCommandAdapter(SpringJpaVehicleRepository jpaVehicleRepository) {
    this.jpaVehicleRepository = jpaVehicleRepository;
  }

  @Override
  public void delete(VehicleId vehicleId) {
    jpaVehicleRepository.deleteById(vehicleId.toString());
  }

  @Override
  public VehicleId save(Vehicle vehicle) {
    VehicleEntity vehicleEntity = VehicleEntity.fromDomain(vehicle);
    VehicleEntity savedVehicleEntity = jpaVehicleRepository.save(vehicleEntity);

    return VehicleId.of(savedVehicleEntity.getId());
  }
}
