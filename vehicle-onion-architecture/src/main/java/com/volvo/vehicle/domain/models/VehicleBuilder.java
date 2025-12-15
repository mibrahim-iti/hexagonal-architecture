package com.volvo.vehicle.domain.models;

import java.time.Year;
import java.util.Objects;

import com.volvo.vehicle.domain.models.objectvalue.BodyType;
import com.volvo.vehicle.domain.models.objectvalue.Chassis;
import com.volvo.vehicle.domain.models.objectvalue.Make;

public class VehicleBuilder {
  private boolean active = true;
  private BodyType bodyType;
  private Chassis chassis;
  private Make make;
  private Year model;

  private VehicleBuilder() {
  }

  public static VehicleBuilder builder() {
    return new VehicleBuilder();
  }

  public VehicleBuilder active(boolean active) {
    this.active = active;
    return this;
  }

  public VehicleBuilder bodyType(String bodyType) {
    this.bodyType = BodyType.of(bodyType);
    return this;
  }

  public VehicleBuilder bodyType(BodyType bodyType) {
    this.bodyType = bodyType;
    return this;
  }

  public Vehicle build() {
    Objects.requireNonNull(chassis, "Chassis is required");
    Objects.requireNonNull(make, "Make is required");
    Objects.requireNonNull(model, "Model year is required");
    Objects.requireNonNull(bodyType, "Body type is required");

    return new Vehicle(chassis, make, model, bodyType, active);
  }

  public VehicleBuilder chassis(String chassis) {
    this.chassis = Chassis.of(chassis);
    return this;
  }

  public VehicleBuilder chassis(Chassis chassis) {
    this.chassis = chassis;
    return this;
  }

  public VehicleBuilder make(String make) {
    this.make = Make.of(make);
    return this;
  }

  public VehicleBuilder make(Make make) {
    this.make = make;
    return this;
  }

  public VehicleBuilder model(Year model) {
    this.model = model;
    return this;
  }

  public VehicleBuilder model(int year) {
    this.model = Year.of(year);
    return this;
  }
}