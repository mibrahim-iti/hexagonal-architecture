package com.volvo.vehicle.adapters.inbound.http.dto.response;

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
