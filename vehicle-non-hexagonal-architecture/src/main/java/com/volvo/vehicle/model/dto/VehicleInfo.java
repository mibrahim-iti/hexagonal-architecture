package com.volvo.vehicle.model.dto;

import java.time.Year;

import com.volvo.vehicle.model.domain.Vehicle;
import com.volvo.vehicle.model.domain.VehicleBuilder;
import com.volvo.vehicle.model.domain.objectvalue.BodyType;
import com.volvo.vehicle.model.domain.objectvalue.Chassis;
import com.volvo.vehicle.model.domain.objectvalue.Make;
import com.volvo.vehicle.util.Validate;

public record VehicleInfo(boolean active, BodyType bodyType, Chassis chassis, Make make, Year model) {
  public VehicleInfo {
    Validate.notNull(bodyType, "bodyType");
    Validate.notNull(chassis, "chassis");
    Validate.notNull(make, "make");
    Validate.notNull(model, "model");
  }

  public Vehicle toVehicle() {
    return VehicleBuilder.builder()
        .chassis(chassis)
        .make(make)
        .model(model)
        .bodyType(bodyType)
        .active(active)
        .build();
  }
}
