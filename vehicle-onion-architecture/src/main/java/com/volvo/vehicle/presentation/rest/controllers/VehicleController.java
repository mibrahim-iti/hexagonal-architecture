package com.volvo.vehicle.presentation.rest.controllers;

import java.net.URI;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.volvo.vehicle.application.dtos.request.CreateVehicleRequest;
import com.volvo.vehicle.application.dtos.request.UpdateVehicleRequest;
import com.volvo.vehicle.application.dtos.response.PagedVehicleResponse;
import com.volvo.vehicle.application.dtos.response.VehicleInfoResponse;
import com.volvo.vehicle.application.usecases.CreateVehicleUseCase;
import com.volvo.vehicle.application.usecases.DeleteVehicleUseCase;
import com.volvo.vehicle.application.usecases.FetchPagedVehiclesUseCase;
import com.volvo.vehicle.application.usecases.FetchVehicleByIdUseCase;
import com.volvo.vehicle.application.usecases.UpdateVehicleUseCase;
import com.volvo.vehicle.domain.exception.VehicleNotFoundException;
import com.volvo.vehicle.domain.models.Vehicle;
import com.volvo.vehicle.domain.models.VehicleId;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
  private final CreateVehicleUseCase createVehicleUseCase;
  private final DeleteVehicleUseCase deleteVehicleUseCase;
  private final FetchPagedVehiclesUseCase fetchPagedVehiclesUseCase;
  private final FetchVehicleByIdUseCase fetchVehicleByIdUseCase;
  private final UpdateVehicleUseCase updateVehicleUseCase;

  public VehicleController(CreateVehicleUseCase createVehicleUseCase, DeleteVehicleUseCase deleteVehicleUseCase,
      FetchPagedVehiclesUseCase fetchPagedVehiclesUseCase, FetchVehicleByIdUseCase fetchVehicleByIdUseCase, UpdateVehicleUseCase updateVehicleUseCase) {
    this.createVehicleUseCase = createVehicleUseCase;
    this.deleteVehicleUseCase = deleteVehicleUseCase;
    this.fetchPagedVehiclesUseCase = fetchPagedVehiclesUseCase;
    this.fetchVehicleByIdUseCase = fetchVehicleByIdUseCase;
    this.updateVehicleUseCase = updateVehicleUseCase;
  }

  @PostMapping
  public ResponseEntity<String> create(@Validated @RequestBody CreateVehicleRequest createVehicleRequest) {
    Vehicle vehicle = createVehicleRequest.toDomain();
    VehicleId vehicleId = createVehicleUseCase.create(vehicle);

    return ResponseEntity.created(URI.create("/api/vehicles/" + vehicleId)).body(vehicleId.toString());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable String id) {
    deleteVehicleUseCase.delete(VehicleId.of(id));

    return ResponseEntity.noContent().build();
  }

  @GetMapping("/{id}")
  public ResponseEntity<VehicleInfoResponse> get(@PathVariable String id) {
    try {
      return ResponseEntity.ok(fetchVehicleByIdUseCase.fetch(VehicleId.of(id)));
    } catch (VehicleNotFoundException exception) {
      return ResponseEntity.notFound().build();
    }
  }

  @GetMapping
  public ResponseEntity<PagedVehicleResponse> list(@RequestParam(name = "page", defaultValue = "0") @Min(0) int page,
      @RequestParam(name = "pageSize", defaultValue = "10") @Min(1) @Max(100) int pageSize) {
    return ResponseEntity.ok(fetchPagedVehiclesUseCase.fetch(page, pageSize));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Void> update(@PathVariable String id, @Validated @RequestBody UpdateVehicleRequest updateVehicleRequest) {
    Vehicle vehicle = updateVehicleRequest.toDomain();
    updateVehicleUseCase.update(VehicleId.of(id), vehicle);

    return ResponseEntity.noContent().build();
  }
}
