package com.varalakshmi.carrental.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.varalakshmi.carrental.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {


List<Booking> findByCustomerNameContainingIgnoreCase(String customerName);

List<Booking> findByBookingStatusIgnoreCase(String bookingStatus);


}
