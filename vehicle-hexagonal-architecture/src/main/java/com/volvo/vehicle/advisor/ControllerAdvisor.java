package com.volvo.vehicle.advisor;

import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.volvo.vehicle.domain.exception.InvalidVehicleDataException;
import com.volvo.vehicle.domain.exception.VehicleNotFoundException;

@ControllerAdvice
public class ControllerAdvisor {
  private final Logger logger = LoggerFactory.getLogger(ControllerAdvisor.class);

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleGeneral(Exception exception) {
    logger.error("Unexpected error", exception);
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(new ErrorResponse("INTERNAL_ERROR", "An unexpected error occurred"));
  }

  @ExceptionHandler(InvalidVehicleDataException.class)
  public ResponseEntity<ErrorResponse> handleInvalidData(InvalidVehicleDataException exception) {
    logger.warn("Invalid vehicle data: {}", exception.getMessage());
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(new ErrorResponse("INVALID_DATA", exception.getMessage()));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException exception) {
    String message = exception.getBindingResult().getFieldErrors().stream()
        .map(error -> error.getField() + ": " + error.getDefaultMessage())
        .collect(Collectors.joining(", "));

    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(new ErrorResponse("VALIDATION_ERROR", message));
  }

  @ExceptionHandler(VehicleNotFoundException.class)
  public ResponseEntity<ErrorResponse> handleVehicleNotFound(VehicleNotFoundException exception) {
    logger.warn("Vehicle not found: {}", exception.getMessage());
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(new ErrorResponse("VEHICLE_NOT_FOUND", exception.getMessage()));
  }

  public record ErrorResponse(String code, String message) {
  }
}
