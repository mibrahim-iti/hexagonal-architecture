package com.volvo.vehicle.application.dtos.response;

import java.util.List;


public record PagedVehicleResponse(
    List<PersistedVehicleResponse> content,
    int page,
    int pageSize,
    long totalElements,
    int totalPages,
    boolean hasNext,
    boolean hasPrevious
) {
}
