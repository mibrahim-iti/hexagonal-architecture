package com.volvo.vehicle.infrastructure.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.volvo.vehicle.application.usecases.CreateVehicleUseCase;
import com.volvo.vehicle.application.usecases.DeleteVehicleUseCase;
import com.volvo.vehicle.application.usecases.FetchPagedVehiclesUseCase;
import com.volvo.vehicle.application.usecases.FetchVehicleByIdUseCase;
import com.volvo.vehicle.application.usecases.UpdateVehicleUseCase;
import com.volvo.vehicle.domain.repositories.VehicleRepository;
import com.volvo.vehicle.domain.services.VehicleService;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "com.volvo.vehicle.infrastructure.persistance")
public class ApplicationConfig {
  @Bean
  CreateVehicleUseCase createVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    return new CreateVehicleUseCase(vehicleRepository, vehicleService);
  }

  @Bean
  DeleteVehicleUseCase deleteVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    return new DeleteVehicleUseCase(vehicleRepository, vehicleService);
  }

  @Bean
  FetchPagedVehiclesUseCase fetchPagedVehiclesUseCase(VehicleRepository vehicleRepository) {
    return new FetchPagedVehiclesUseCase(vehicleRepository);
  }

  @Bean
  FetchVehicleByIdUseCase fetchVehicleByIdUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    return new FetchVehicleByIdUseCase(vehicleRepository, vehicleService);
  }

  @Bean
  UpdateVehicleUseCase updateVehicleUseCase(VehicleRepository vehicleRepository, VehicleService vehicleService) {
    return new UpdateVehicleUseCase(vehicleRepository, vehicleService);
  }

  @Bean
  VehicleService vehicleService() {
    return new VehicleService();
  }
}
