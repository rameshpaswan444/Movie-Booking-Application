package com.example.MovieBooking.Application.service;

import com.example.MovieBooking.Application.dto.BookingDto;
import com.example.MovieBooking.Application.entity.Booking;
import com.example.MovieBooking.Application.entity.BookingStatus;

import java.util.List;

public interface BookingService {

    public Booking createBooking(BookingDto bookingDto);
    public List<Booking> getUserBookings(Long id);
    public List<Booking> getShowBookings(Long id);
    public Booking confirmBooking(Long id);
    public Booking cancelBooking(Long id);
   // public Booking getBookingByStatus(BookingStatus bookingStatus);


}
