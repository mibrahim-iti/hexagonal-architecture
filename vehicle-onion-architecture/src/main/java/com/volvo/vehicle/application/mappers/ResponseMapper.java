package com.volvo.vehicle.application.mappers;

import java.util.List;

import com.volvo.vehicle.application.dtos.response.PagedVehicleResponse;
import com.volvo.vehicle.application.dtos.response.PersistedVehicleResponse;
import com.volvo.vehicle.application.dtos.response.VehicleInfoResponse;
import com.volvo.vehicle.domain.models.Vehicle;
import com.volvo.vehicle.domain.models.objectvalue.PagedResult;

public class ResponseMapper {
  private ResponseMapper() {
    throw new IllegalStateException();
  }

  public static PagedVehicleResponse toPagedVehicleResponse(PagedResult<Vehicle> pagedResult) {
    List<PersistedVehicleResponse> vehicleResponses = pagedResult.content().stream()
        .map(ResponseMapper::toVehicleWithIdResponse)
        .toList();

    return new PagedVehicleResponse(
        vehicleResponses,
        pagedResult.page(),
        pagedResult.pageSize(),
        pagedResult.totalElements(),
        pagedResult.totalPages(),
        pagedResult.hasNext(),
        pagedResult.hasPrevious()
    );
  }

  public static VehicleInfoResponse toVehicleResponse(Vehicle vehicle) {
    return new VehicleInfoResponse(vehicle.isActive(), vehicle.getBodyType().value(), vehicle.getChassis().value(), vehicle.getMake().value(),
        vehicle.getModel().getValue());
  }

  private static PersistedVehicleResponse toVehicleWithIdResponse(Vehicle vehicle) {
    return new PersistedVehicleResponse(vehicle.isActive(), vehicle.getBodyType().value(), vehicle.getChassis().value(),
        vehicle.getId(), vehicle.getMake().value(), vehicle.getModel().getValue());
  }
}
