package com.volvo.vehicle.domain.models;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.Objects;

import com.volvo.vehicle.domain.models.objectvalue.BodyType;
import com.volvo.vehicle.domain.models.objectvalue.Chassis;
import com.volvo.vehicle.domain.models.objectvalue.Make;
import com.volvo.vehicle.domain.util.Validate;

public class Vehicle {
  private boolean active;
  private BodyType bodyType;
  private final Chassis chassis;
  private LocalDateTime createdAt;
  private String id;
  private Make make;
  private Year model;
  private LocalDateTime updatedAt;

  private Vehicle() {
    throw new IllegalStateException("Vehicle no argument constructor must never used.");
  }

  public Vehicle(Chassis chassis, Make make, Year model, BodyType bodyType, boolean active) {
    Validate.notNull(chassis, "chassis");
    Validate.notNull(make, "make");
    Validate.notNull(model, "model");
    Validate.notNull(bodyType, "bodyType");

    this.chassis = chassis;
    this.make = make;
    this.model = model;
    this.bodyType = bodyType;
    this.active = active;
  }

  public static Vehicle reconstitute(Chassis chassis, Make make, Year model, BodyType bodyType, boolean active, VehicleMetadata vehicleMetadata) {
    Vehicle vehicle = new Vehicle(chassis, make, model, bodyType, active);
    vehicle.id = vehicleMetadata.id();
    vehicle.createdAt = vehicleMetadata.createdAt();
    vehicle.updatedAt = vehicleMetadata.updatedAt();
    return vehicle;
  }

  public void activate() {
    this.active = true;
  }

  public void deactivate() {
    this.active = false;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (!(o instanceof Vehicle v))
      return false;
    return Objects.equals(id, v.id);
  }

  public BodyType getBodyType() {
    return bodyType;
  }

  public Chassis getChassis() {
    return chassis;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public String getId() {
    return id;
  }

  public Make getMake() {
    return make;
  }

  public Year getModel() {
    return model;
  }

  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  public boolean isActive() {
    return active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  @Override
  public String toString() {
    return "Vehicle{" +
        "id=" + id +
        ", chassis=" + chassis +
        ", make=" + make +
        ", model=" + model +
        ", bodyType=" + bodyType +
        ", active=" + active +
        '}';
  }

  public void updateDetails(BodyType bodyType, Make make, Year model) {
    Validate.notNull(make, "make");
    Validate.notNull(model, "model");
    Validate.notNull(bodyType, "bodyType");

    activate();
    this.make = make;
    this.model = model;
    this.bodyType = bodyType;
  }
}
