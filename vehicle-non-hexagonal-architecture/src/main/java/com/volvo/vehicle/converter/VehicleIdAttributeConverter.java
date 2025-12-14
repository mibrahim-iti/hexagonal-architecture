package com.volvo.vehicle.converter;

import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class VehicleIdAttributeConverter implements AttributeConverter<UUID, String> {
  @Override
  public String convertToDatabaseColumn(UUID vehicleId) {
    return Objects.isNull(vehicleId) ? null : vehicleId.toString();
  }

  @Override
  public UUID convertToEntityAttribute(String dbData) {
    return Objects.isNull(dbData) ? null : UUID.fromString(dbData);
  }
}
