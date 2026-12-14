package com.varalakshmi.carrental.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import com.varalakshmi.carrental.entity.Car;
import com.varalakshmi.carrental.service.CarService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/cars")
public class CarController {

private final CarService carService;

public CarController(CarService carService) {
    this.carService = carService;
}

@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public Car addCar(@Valid @RequestBody Car car) {
    return carService.addCar(car);
}


@GetMapping
public List<Car> getAllCars() {
    return carService.getAllCars();
}

@GetMapping("/{id}")
public Car getCarById(@PathVariable Long id) {
    return carService.getCarById(id);
}
@GetMapping("/search")
public List<Car> searchCars(
@RequestParam(required = false) String brand,
@RequestParam(required = false) String fuelType) {

if (brand != null && !brand.isBlank()) {
    return carService.searchCarsByBrand(brand);
}

if (fuelType != null && !fuelType.isBlank()) {
    return carService.searchCarsByFuelType(fuelType);
}

return carService.getAllCars();


}

@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public void deleteCar(@PathVariable Long id) {
    carService.deleteCar(id);
}
@PutMapping("/{id}")
public ResponseEntity<Car> updateCar(
        @PathVariable Long id,
        @Valid @RequestBody Car car) {

    Car updatedCar = carService.updateCar(id, car);

    if (updatedCar == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(updatedCar);
}

}
