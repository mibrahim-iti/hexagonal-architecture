package com.volvo.vehicle.application.dtos.response;

public record PersistedVehicleResponse(Boolean active, String bodyType, String chassis, String id, String make, int model) {
}
