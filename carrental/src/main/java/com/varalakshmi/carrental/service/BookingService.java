package com.varalakshmi.carrental.service;

import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;

import com.varalakshmi.carrental.entity.Booking;
import com.varalakshmi.carrental.entity.Car;
import com.varalakshmi.carrental.repository.BookingRepository;
import com.varalakshmi.carrental.repository.CarRepository;

@Service
public class BookingService {


private final BookingRepository bookingRepository;
private final CarRepository carRepository;

public BookingService(BookingRepository bookingRepository,
                      CarRepository carRepository) {
    this.bookingRepository = bookingRepository;
    this.carRepository = carRepository;
}

public Booking createBooking(Booking booking, Long carId) {

    if (booking.getStartDate() == null || booking.getEndDate() == null) {
        throw new IllegalArgumentException("Start date and end date are required");
    }

    if (booking.getStartDate().isBefore(java.time.LocalDate.now())) {
        throw new IllegalArgumentException("Start date cannot be in the past");
    }

    if (!booking.getEndDate().isAfter(booking.getStartDate())) {
        throw new IllegalArgumentException("End date must be after start date");
    }

    Car car = carRepository.findById(carId)
            .orElseThrow(() -> new IllegalArgumentException("Car not found"));

    if (!"AVAILABLE".equalsIgnoreCase(car.getStatus())) {
        throw new IllegalArgumentException("Car is not available for booking");
    }

    long rentalDays = ChronoUnit.DAYS.between(
            booking.getStartDate(), booking.getEndDate());

    double totalPrice = rentalDays * car.getPricePerDay();

    booking.setCar(car);
    booking.setTotalPrice(totalPrice);
    booking.setBookingStatus("CONFIRMED");

    return bookingRepository.save(booking);
}

public List<Booking> getAllBookings() {
    return bookingRepository.findAll();
}

public List<Booking> searchBookingsByCustomer(String customerName) {
    return bookingRepository
            .findByCustomerNameContainingIgnoreCase(customerName);
}


}
