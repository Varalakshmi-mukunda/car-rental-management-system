package com.varalakshmi.carrental.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "cars")
public class Car {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@NotBlank(message = "Brand cannot be empty")
private String brand;

@NotBlank(message = "Model cannot be empty")
private String model;

@NotBlank(message = "Fuel type cannot be empty")
private String fuelType;

@NotNull(message = "Seating capacity is required")
@Min(value = 1, message = "Seating capacity must be at least 1")
private Integer seatingCapacity;

@NotNull(message = "Price per day is required")
@Positive(message = "Price per day must be greater than zero")
private Double pricePerDay;

@NotBlank(message = "Status cannot be empty")
private String status;

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getBrand() {
    return brand;
}

public void setBrand(String brand) {
    this.brand = brand;
}

public String getModel() {
    return model;
}

public void setModel(String model) {
    this.model = model;
}

public String getFuelType() {
    return fuelType;
}

public void setFuelType(String fuelType) {
    this.fuelType = fuelType;
}

public Integer getSeatingCapacity() {
    return seatingCapacity;
}

public void setSeatingCapacity(Integer seatingCapacity) {
    this.seatingCapacity = seatingCapacity;
}

public Double getPricePerDay() {
    return pricePerDay;
}

public void setPricePerDay(Double pricePerDay) {
    this.pricePerDay = pricePerDay;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}


}

