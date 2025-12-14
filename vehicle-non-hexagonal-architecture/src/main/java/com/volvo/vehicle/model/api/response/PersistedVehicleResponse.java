package com.volvo.vehicle.model.api.response;

public record PersistedVehicleResponse(Boolean active, String bodyType, String chassis, String id, String make, String model) {
}
