package com.varalakshmi.carrental.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.varalakshmi.carrental.entity.Car;

public interface CarRepository extends JpaRepository<Car, Long> {

// Search cars by brand
List<Car> findByBrandContainingIgnoreCase(String brand);

// Search cars by fuel type
List<Car> findByFuelTypeIgnoreCase(String fuelType);


}
