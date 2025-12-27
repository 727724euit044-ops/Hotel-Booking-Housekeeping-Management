package com.examly.springapp.service;

import com.examly.springapp.model.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingService {
    Booking addBooking(Booking booking);
    Booking updateBooking(Long id, Booking booking);
    Optional<Booking> getBookingById(Long id);
    List<Booking> getAllBookings();
    void deleteBooking(Long id);
}

