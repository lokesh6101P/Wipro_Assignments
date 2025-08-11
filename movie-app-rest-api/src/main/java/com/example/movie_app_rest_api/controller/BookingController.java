package com.example.movie_app_rest_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.movie_app_rest_api.model.Booking;
import com.example.movie_app_rest_api.service.BookingService;

@RestController
@RequestMapping("/api")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @PostMapping("/bookings")
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @GetMapping("/bookings/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        Booking booking = bookingService.getBookingById(id);
        return new ResponseEntity<>(booking, HttpStatus.OK);
    }

    @PutMapping("/bookings/{id}")
    public Booking updateBooking(@RequestBody Booking booking, @PathVariable Long id) {
        Booking existing = bookingService.getBookingById(id);
        existing.setBookingDate(booking.getBookingDate());
        existing.setSeats(booking.getSeats());
        existing.setCustomerId(booking.getCustomerId());
        existing.setMovieId(booking.getMovieId());
        existing.setTheaterId(booking.getTheaterId());
        return bookingService.createBooking(existing);
    }

    @DeleteMapping("/bookings/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return "Booking deleted with ID " + id;
    }
}
