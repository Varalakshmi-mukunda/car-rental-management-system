package com.varalakshmi.carrental.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookings")
public class Booking {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String customerName;

private LocalDate startDate;

private LocalDate endDate;

private Double totalPrice;

private String bookingStatus;

@ManyToOne
@JoinColumn(name = "car_id", nullable = false)
private Car car;

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getCustomerName() {
    return customerName;
}

public void setCustomerName(String customerName) {
    this.customerName = customerName;
}

public LocalDate getStartDate() {
    return startDate;
}

public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
}

public LocalDate getEndDate() {
    return endDate;
}

public void setEndDate(LocalDate endDate) {
    this.endDate = endDate;
}

public Double getTotalPrice() {
    return totalPrice;
}

public void setTotalPrice(Double totalPrice) {
    this.totalPrice = totalPrice;
}

public String getBookingStatus() {
    return bookingStatus;
}

public void setBookingStatus(String bookingStatus) {
    this.bookingStatus = bookingStatus;
}

public Car getCar() {
    return car;
}

public void setCar(Car car) {
    this.car = car;
}

}
