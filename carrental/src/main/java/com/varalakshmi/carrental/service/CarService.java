package com.varalakshmi.carrental.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.varalakshmi.carrental.entity.Car;
import com.varalakshmi.carrental.repository.CarRepository;

@Service
public class CarService {

private final CarRepository carRepository;

public CarService(CarRepository carRepository) {
    this.carRepository = carRepository;
}

public Car addCar(Car car) {
    return carRepository.save(car);
}

public List<Car> getAllCars() {
    return carRepository.findAll();
}

public Car getCarById(Long id) {
    return carRepository.findById(id).orElse(null);
}

public void deleteCar(Long id) {
    carRepository.deleteById(id);
}

public Car updateCar(Long id, Car updatedCar) {
    Car existingCar = carRepository.findById(id).orElse(null);

    if (existingCar == null) {
        return null;
    }

    existingCar.setBrand(updatedCar.getBrand());
    existingCar.setModel(updatedCar.getModel());
    existingCar.setFuelType(updatedCar.getFuelType());
    existingCar.setSeatingCapacity(updatedCar.getSeatingCapacity());
    existingCar.setPricePerDay(updatedCar.getPricePerDay());
    existingCar.setStatus(updatedCar.getStatus());
    return carRepository.save(existingCar);
}

public List<Car> searchCarsByBrand(String brand) {
    return carRepository.findByBrandContainingIgnoreCase(brand);
}

public List<Car> searchCarsByFuelType(String fuelType) {
    return carRepository.findByFuelTypeIgnoreCase(fuelType);
}
}

