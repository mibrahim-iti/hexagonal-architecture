package com.volvo.vehicle.domain.models;

import java.time.LocalDateTime;

public record VehicleMetadata(String id, LocalDateTime createdAt, LocalDateTime updatedAt) {
}
