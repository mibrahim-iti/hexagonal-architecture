package com.volvo.vehicle.infrastructure.services;

//import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.volvo.vehicle.application.ports.VehicleEventPublisher;
import com.volvo.vehicle.domain.models.Vehicle;

@Component
public class KafkaVehicleEventPublisher implements VehicleEventPublisher {
  @Override
  public void vehicleCreated(Vehicle vehicle) {
    throw new UnsupportedOperationException("Not yet implemented");
  }

  @Override
  public void vehicleDeleted(Vehicle vehicle) {
    throw new UnsupportedOperationException("Not yet implemented");
  }

  @Override
  public void vehicleUpdated(Vehicle vehicle) {
    throw new UnsupportedOperationException("Not yet implemented");
  }

  //  private final KafkaTemplate<String, VehicleEventMessage> kafkaTemplate;
  //  private final String topic = "vehicle-events";
  //
  //  public KafkaVehicleEventPublisher(KafkaTemplate<String, VehicleEventMessage> kafkaTemplate) {
  //    this.kafkaTemplate = kafkaTemplate;
  //  }
  //
  //  @Override
  //  public void vehicleCreated(Vehicle vehicle) {
  //    kafkaTemplate.send(topic, VehicleEventMessage.fromVehicle(vehicle, EventAction.CREATED));
  //  }
  //
  //  @Override
  //  public void vehicleDeleted(Vehicle vehicle) {
  //    kafkaTemplate.send(topic, VehicleEventMessage.fromVehicle(vehicle, EventAction.DELETED));
  //  }
  //
  //  @Override
  //  public void vehicleUpdated(Vehicle vehicle) {
  //    kafkaTemplate.send(topic, VehicleEventMessage.fromVehicle(vehicle, EventAction.UPDATED));
  //  }
}
