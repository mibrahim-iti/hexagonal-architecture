package com.volvo.vehicle.adapters.inbound.http.dto.response;

public record VehicleInfoResponse(Boolean active, String bodyType, String chassis, String make, int model) {
}
