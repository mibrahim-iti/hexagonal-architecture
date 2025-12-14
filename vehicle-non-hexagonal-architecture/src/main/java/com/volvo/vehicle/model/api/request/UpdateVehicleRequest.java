package com.volvo.vehicle.model.api.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateVehicleRequest(@NotBlank @Size(max = 100) String chassis,
                                   @NotBlank @Size(max = 100) String make,
                                   @Min(2000) int model,
                                   @NotBlank @Size(max = 50) String bodyType,
                                   @NotNull Boolean active) {
}
