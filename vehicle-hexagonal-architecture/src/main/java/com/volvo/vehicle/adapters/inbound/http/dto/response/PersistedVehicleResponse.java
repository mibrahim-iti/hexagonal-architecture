package com.volvo.vehicle.adapters.inbound.http.dto.response;

public record PersistedVehicleResponse(Boolean active, String bodyType, String chassis, String id, String make, int model) {
}
