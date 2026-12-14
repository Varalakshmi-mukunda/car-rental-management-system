package com.varalakshmi.carrental.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.varalakshmi.carrental.entity.Booking;
import com.varalakshmi.carrental.service.BookingService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

private final BookingService bookingService;

public BookingController(BookingService bookingService) {
    this.bookingService = bookingService;
}

@PostMapping("/{carId}")
public Booking createBooking(
        @PathVariable Long carId,
        @RequestBody Booking booking) {

    return bookingService.createBooking(booking, carId);
}

@GetMapping
public List<Booking> getAllBookings() {
    return bookingService.getAllBookings();
}

@GetMapping("/search")
public List<Booking> searchBookings(
        @RequestParam String customerName) {

    return bookingService.searchBookingsByCustomer(customerName);
}

}
