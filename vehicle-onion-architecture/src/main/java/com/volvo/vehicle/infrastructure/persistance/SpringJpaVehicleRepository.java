package com.volvo.vehicle.infrastructure.persistance;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.volvo.vehicle.infrastructure.persistance.entity.VehicleEntity;

@Repository
public interface SpringJpaVehicleRepository extends JpaRepository<VehicleEntity, String> {
}
