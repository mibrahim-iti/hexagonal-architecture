package com.volvo.vehicle.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.volvo.vehicle.domain.service.VehicleActivationService;
import com.volvo.vehicle.domain.service.VehicleCommandService;
import com.volvo.vehicle.domain.service.VehicleQueryService;
import com.volvo.vehicle.ports.in.VehicleActivationPort;
import com.volvo.vehicle.ports.in.VehicleCommandPort;
import com.volvo.vehicle.ports.in.VehicleQueryPort;
import com.volvo.vehicle.ports.out.VehicleRepositoryCommandPort;
import com.volvo.vehicle.ports.out.VehicleRepositoryQueryPort;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "com.volvo.vehicle.adapters.outbound.persistence")
public class ApplicationConfig {
  @Bean
  VehicleActivationPort vehicleActivationPort(VehicleRepositoryCommandPort vehicleRepositoryCommand, VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    return new VehicleActivationService(vehicleRepositoryCommand, vehicleRepositoryQuery);
  }

  @Bean
  VehicleCommandPort vehicleCommandPort(VehicleRepositoryCommandPort vehicleRepositoryCommand, VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    return new VehicleCommandService(vehicleRepositoryCommand, vehicleRepositoryQuery);
  }

  @Bean
  VehicleQueryPort vehicleQueryPort(VehicleRepositoryQueryPort vehicleRepositoryQuery) {
    return new VehicleQueryService(vehicleRepositoryQuery);
  }
}
