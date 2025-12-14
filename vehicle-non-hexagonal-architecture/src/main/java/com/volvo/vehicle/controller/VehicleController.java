package com.volvo.vehicle.controller;

import java.net.URI;
import java.util.List;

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

import com.volvo.vehicle.mapper.RequestMapper;
import com.volvo.vehicle.mapper.ResponseMapper;
import com.volvo.vehicle.model.api.request.CreateVehicleRequest;
import com.volvo.vehicle.model.api.request.UpdateVehicleRequest;
import com.volvo.vehicle.model.api.response.PersistedVehicleResponse;
import com.volvo.vehicle.model.api.response.VehicleInfoResponse;
import com.volvo.vehicle.model.domain.VehicleId;
import com.volvo.vehicle.service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
  private final VehicleService vehicleService;

  public VehicleController(VehicleService vehicleService) {
    this.vehicleService = vehicleService;
  }

  @PostMapping
  public ResponseEntity<String> create(@Validated @RequestBody CreateVehicleRequest createVehicleRequest) {
    String id = vehicleService.createVehicle(RequestMapper.toVehicleDto(createVehicleRequest));

    return ResponseEntity.created(URI.create("/api/vehicles/" + id)).body(id);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable String id) {
    vehicleService.deleteVehicle(VehicleId.of(id));

    return ResponseEntity.noContent().build();
  }

  @GetMapping("/{id}")
  public ResponseEntity<VehicleInfoResponse> get(@PathVariable String id) {
    return vehicleService.getVehicle(VehicleId.of(id))
        .map(vehicleDto -> ResponseEntity.ok(ResponseMapper.toVehicleResponse(vehicleDto)))
        .orElse(ResponseEntity.notFound().build());
  }

  @GetMapping
  public ResponseEntity<List<PersistedVehicleResponse>> list(@RequestParam(name = "page", defaultValue = "0") int page,
      @RequestParam(name = "pageSize", defaultValue = "5") int pageSize) {
    return ResponseEntity.ok(ResponseMapper.toVehiclesWithIdResponse(vehicleService.listVehicles(page, pageSize)));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Void> update(@PathVariable String id, @Validated @RequestBody UpdateVehicleRequest updateVehicleRequest) {
    vehicleService.updateVehicle(VehicleId.of(id), RequestMapper.toVehicleDto(updateVehicleRequest));

    return ResponseEntity.noContent().build();
  }
}
