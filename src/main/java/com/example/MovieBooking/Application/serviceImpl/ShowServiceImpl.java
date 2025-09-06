package com.example.MovieBooking.Application.serviceImpl;

import com.example.MovieBooking.Application.dto.ShowDto;
import com.example.MovieBooking.Application.entity.Booking;
import com.example.MovieBooking.Application.entity.Movie;
import com.example.MovieBooking.Application.entity.Show;
import com.example.MovieBooking.Application.entity.Theater;
import com.example.MovieBooking.Application.repo.MovieRepo;
import com.example.MovieBooking.Application.repo.ShowRepo;
import com.example.MovieBooking.Application.repo.TheaterRepo;
import com.example.MovieBooking.Application.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShowServiceImpl implements ShowService {

    @Autowired
    private ShowRepo showRepo;

    @Autowired
    private MovieRepo movieRepo;

    @Autowired
    private TheaterRepo theaterRepo;

    @Override
    public Show createShow(ShowDto showDto) {
        Movie movie = movieRepo.findById(showDto.getMovieId()).orElseThrow((
        )->new RuntimeException("No movie found" +showDto.getMovieId()));

        Theater theater = theaterRepo.findById(showDto.getTheaterId()).orElseThrow(()->
                new RuntimeException("No movie Found" +showDto.getTheaterId()));

        Show show = new Show();
        show.setShowTime(showDto.getShowTime());
        show.setPrice(showDto.getPrice());
        show.setMovie(movie);
        show.setTheater(theater);

        return showRepo.save(show);

    }

    @Override
    public List<Show> getAllShows() {
        return showRepo.findAll();
    }

    @Override
    public List<Show> getShowByMovie(Long movieId) {
        Optional<List<Show>> list = showRepo.findByMovieId(movieId);
        if (list.isPresent()){
            return list.get();
        }
        else  throw new RuntimeException("No shows available for the movie");
    }

    @Override
    public List<Show> getShowByTheater(Long theaterId) {
        Optional<List<Show>> list = showRepo.findByTheaterId(theaterId);
        if (list.isPresent()){
            return list.get();
        }
        else throw new RuntimeException("No Shows available");
    }

    @Override
    public Show updateShow(Long id, ShowDto showDto) {
        Show show = showRepo.findById(id).orElseThrow(()->
                new RuntimeException("No shows available for the id"+id));

        Movie movie = movieRepo.findById(showDto.getMovieId()).orElseThrow((
        )->new RuntimeException("No movie found" +showDto.getMovieId()));

        Theater theater = theaterRepo.findById(showDto.getTheaterId()).orElseThrow(()->
                new RuntimeException("No movie Found" +showDto.getTheaterId()));

        show.setShowTime(showDto.getShowTime());
        show.setPrice(showDto.getPrice());
        show.setMovie(movie);
        show.setTheater(theater);
        return showRepo.save(show);
    }

    @Override
    public void deleteShow(Long id) {

        if (!showRepo.existsById(id)){
            throw new RuntimeException("No show available for the id"+id);

        }
        List<Booking> bookings = showRepo.findById(id).get().getBookings();
        if (!bookings.isEmpty()){
            throw new RuntimeException("can't delete show with existing bookings");
        }
        showRepo.deleteById(id);
    }
}
