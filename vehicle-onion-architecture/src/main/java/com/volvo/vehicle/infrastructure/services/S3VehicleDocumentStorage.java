package com.volvo.vehicle.infrastructure.services;

import org.springframework.stereotype.Component;

import com.volvo.vehicle.application.ports.VehicleDocumentStorage;
import com.volvo.vehicle.domain.models.VehicleId;

@Component
public class S3VehicleDocumentStorage implements VehicleDocumentStorage {
  @Override
  public byte[] retrieve(VehicleId vehicleId) {
    throw new UnsupportedOperationException("Not yet implemented");
  }

  @Override
  public void store(VehicleId vehicleId, byte[] content) {
    throw new UnsupportedOperationException("Not yet implemented");
  }

  //  private final AmazonS3 s3Client;
  //  private final String bucketName;
  //
  //  public S3VehicleDocumentStorage(AmazonS3 s3Client, String bucketName) {
  //    this.s3Client = s3Client;
  //    this.bucketName = bucketName;
  //  }
  //
  //  @Override
  //  public void store(VehicleId vehicleId, byte[] content) {
  //    ObjectMetadata metadata = new ObjectMetadata();
  //    metadata.setContentLength(content.length);
  //    s3Client.putObject(bucketName, vehicleId.toString(), new ByteArrayInputStream(content), metadata);
  //  }
  //
  //  @Override
  //  public byte[] retrieve(VehicleId vehicleId) {
  //    S3Object obj = s3Client.getObject(bucketName, vehicleId.toString());
  //    return obj.getObjectContent().readAllBytes();
  //  }
}
