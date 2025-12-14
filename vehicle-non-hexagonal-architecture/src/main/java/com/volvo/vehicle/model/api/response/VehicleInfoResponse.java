package com.volvo.vehicle.model.api.response;

public record VehicleInfoResponse(Boolean active, String bodyType, String chassis, String make, String model) {
}
