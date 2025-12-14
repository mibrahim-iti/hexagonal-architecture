package com.volvo.vehicle.model.domain;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.Objects;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.volvo.vehicle.model.domain.objectvalue.BodyType;
import com.volvo.vehicle.model.domain.objectvalue.Chassis;
import com.volvo.vehicle.model.domain.objectvalue.Make;
import com.volvo.vehicle.model.dto.PersistedVehicle;
import com.volvo.vehicle.util.Validate;

@Entity
@Table(name = "vehicles", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"chassis"})
})
public class Vehicle {
  @Column(nullable = false)
  private boolean active;

  @Embedded
  @AttributeOverride(name = "value", column = @Column(name = "body_type", nullable = false, length = 50))
  private BodyType bodyType;

  @Embedded
  @AttributeOverride(name = "value", column = @Column(name = "chassis", nullable = false, length = 100, unique = true))
  private Chassis chassis;
  @CreationTimestamp
  private LocalDateTime createdAt;
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;
  @Embedded
  @AttributeOverride(name = "value", column = @Column(name = "make", nullable = false, length = 100))
  private Make make;
  @Column(nullable = false)
  private Year model;
  @UpdateTimestamp
  private LocalDateTime updatedAt;

  protected Vehicle() {
  } // JPA constructor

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

  public PersistedVehicle toVehicleData() {
    return PersistedVehicle.from(this);
  }

  public void updateDetails(BodyType bodyType, Make make, Year model) {
    Validate.notNull(make, "make");
    Validate.notNull(model, "model");
    Validate.notNull(bodyType, "bodyType");

    this.make = make;
    this.model = model;
    this.bodyType = bodyType;
  }
}
