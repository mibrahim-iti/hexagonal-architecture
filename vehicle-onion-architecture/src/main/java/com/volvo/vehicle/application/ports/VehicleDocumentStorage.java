package com.volvo.vehicle.application.ports;

import com.volvo.vehicle.domain.models.VehicleId;

public interface VehicleDocumentStorage {
  byte[] retrieve(VehicleId vehicleId);

  void store(VehicleId vehicleId, byte[] content);
}
