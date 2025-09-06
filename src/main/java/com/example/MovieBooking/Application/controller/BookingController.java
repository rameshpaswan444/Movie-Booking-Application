package com.example.MovieBooking.Application.controller;

import com.example.MovieBooking.Application.dto.BookingDto;
import com.example.MovieBooking.Application.entity.Booking;
import com.example.MovieBooking.Application.entity.BookingStatus;
import com.example.MovieBooking.Application.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;


    @PostMapping("/createBooking")
    public ResponseEntity<Booking> createBooking(@RequestBody BookingDto bookingDto) {
        return ResponseEntity.ok(bookingService.createBooking(bookingDto));

    }

    @GetMapping("/getUserBookings/{id}")
    public ResponseEntity<List<Booking>> getUserBookings(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getUserBookings(id));

    }

    @GetMapping("/getShowBookings/{id}")
    public ResponseEntity<List<Booking>> getShowBookings(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getShowBookings(id));

    }
    @PutMapping("/{id}/confirm")
    public ResponseEntity<Booking> confirmBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.confirmBooking(id));
    }
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Booking> cancelBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.cancelBooking(id));
    }

//    @GetMapping("/getBookingByStatus/{bookingStatus}")
//    public ResponseEntity<List<Booking>> getBookingByStatus(@PathVariable BookingStatus bookingStatus){
//        return ResponseEntity.ok(bookingService.getBookingByStatus(bookingStatus));
//    }


}
