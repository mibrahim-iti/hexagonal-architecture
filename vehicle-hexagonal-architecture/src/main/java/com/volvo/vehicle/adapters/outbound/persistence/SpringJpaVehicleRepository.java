package com.volvo.vehicle.adapters.outbound.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.volvo.vehicle.adapters.outbound.persistence.entity.VehicleEntity;

@Repository
public interface SpringJpaVehicleRepository extends JpaRepository<VehicleEntity, String> {
}
