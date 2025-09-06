package com.example.MovieBooking.Application.serviceImpl;

import com.example.MovieBooking.Application.dto.BookingDto;
import com.example.MovieBooking.Application.entity.Booking;
import com.example.MovieBooking.Application.entity.BookingStatus;
import com.example.MovieBooking.Application.entity.Show;
import com.example.MovieBooking.Application.entity.User;
import com.example.MovieBooking.Application.repo.BookingRepo;
import com.example.MovieBooking.Application.repo.ShowRepo;
import com.example.MovieBooking.Application.repo.UserRepo;
import com.example.MovieBooking.Application.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private ShowRepo showRepo;

    @Autowired
    private UserRepo userRepo;

    @Override
    public Booking createBooking(BookingDto bookingDto) {
        Show show = showRepo.findById(bookingDto.getShowId()).orElseThrow(()->new RuntimeException("No show found"));
        if (!isSeatsAvailable(show.getId(), bookingDto.getNumberOfSeats())){
            throw new RuntimeException("Not enough seats are available.");
        }
        if (bookingDto.getSeatNumbers().size() != bookingDto.getNumberOfSeats()){
            throw new RuntimeException("Seat numbers and number of seats must be equal");
        }
        validateDuplicateSeats(show.getId(), bookingDto.getSeatNumbers());
        User user = userRepo.findById(bookingDto.getUserId())
                .orElseThrow(()->new RuntimeException("User Not Found."));

        Booking booking = new Booking();
        booking.setShow(show);
        booking.setNumberOfSeats(bookingDto.getNumberOfSeats());
        booking.setSeatNumbers(bookingDto.getSeatNumbers());
        booking.setPrice(calculateTotalAmount(show.getPrice(), bookingDto.getNumberOfSeats()));
        booking.setBookingTime(LocalDateTime.now());
        booking.setBookingStatus(BookingStatus.PENDING);

        return bookingRepo.save(booking);

    }
    public boolean isSeatsAvailable(Long showId, Integer numberOfSeats){
        Show show = showRepo.findById(showId).orElseThrow(()->new RuntimeException("No show found"));

        int bookedSeats = show.getBookings().stream()
                .filter(booking -> booking.getBookingStatus() != BookingStatus.CANCELLED)
                .mapToInt(Booking::getNumberOfSeats)
                .sum();
        return (show.getTheater().getTheaterCapacity() - bookedSeats) >= numberOfSeats;
    }
    public void validateDuplicateSeats(Long showId, List<String> seatNumbers){
        Show show = showRepo.findById(showId).orElseThrow(()->new RuntimeException("No show found"));

        Set<String> occupiedSeats = show.getBookings().stream()
                .filter(b->b.getBookingStatus() != BookingStatus.CANCELLED)
                .flatMap(b->b.getSeatNumbers().stream())
                .collect(Collectors.toSet());

        List<String> duplicateSeats = seatNumbers.stream()
                .filter(occupiedSeats::contains)
                .collect(Collectors.toList());

        if (!duplicateSeats.isEmpty()){
            throw new RuntimeException("Seats are already booked.");
        }

    }
    public Double calculateTotalAmount(Double price, Integer numberOfSeats){
        return price * numberOfSeats;
    }

    @Override
    public List<Booking> getUserBookings(Long id) {
        return bookingRepo.findByUserId(id);
    }

    @Override
    public List<Booking> getShowBookings(Long id) {
        return bookingRepo.findByShowId(id);
    }

    @Override
    public Booking confirmBooking(Long id) {
        Booking booking = bookingRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Booking not found"));

        if (booking.getBookingStatus() != BookingStatus.PENDING){
            throw  new RuntimeException("Booking is not in pending state.");
        }
        // payment process
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        return bookingRepo.save(booking);
    }

    @Override
    public Booking cancelBooking(Long id) {
        Booking booking = bookingRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Booking not found"));

        validateCancellation(booking);
        booking.setBookingStatus(BookingStatus.CANCELLED);
        return bookingRepo.save(booking);
    }
    public void validateCancellation(Booking booking){
        LocalDateTime showTime = booking.getShow().getShowTime();
        LocalDateTime deadlineTime = showTime.minusHours(2);

        if (LocalDateTime.now().isAfter(deadlineTime)){
            throw new RuntimeException("Cannot cancel the booking.");
        }
        if (booking.getBookingStatus() == BookingStatus.CANCELLED){
            throw new RuntimeException("Booking is already cancelled.");
        }
    }

//    @Override
//    public List<Booking> getBookingByStatus(BookingStatus bookingStatus) {
//        return bookingRepo.findByBookingStatus(bookingStatus);
//    }
}
