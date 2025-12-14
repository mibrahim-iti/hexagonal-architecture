package com.volvo.vehicle.adapters.inbound.http.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import com.volvo.vehicle.domain.model.Vehicle;
import com.volvo.vehicle.domain.model.VehicleBuilder;

public record CreateVehicleRequest(@NotBlank @Pattern(regexp = "^[A-HJ-NPR-Z0-9]{17}$", message = "Invalid VIN format") String chassis,
                                   @NotBlank @Size(max = 100) String make,
                                   @Min(value = 1900, message = "Year must be after 1900") int model,
                                   @NotBlank @Pattern(regexp = "^(CONVERTIBLE|COUPE|HATCHBACK|SEDAN|SUV|TRUCK|VAN)$", message = "Invalid body type") String bodyType,
                                   @NotNull Boolean active) {
  public Vehicle toDomain() {
    return VehicleBuilder.builder()
        .chassis(chassis)
        .make(make)
        .model(model)
        .bodyType(bodyType)
        .active(active)
        .build();
  }
}
