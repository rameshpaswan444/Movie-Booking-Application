package com.example.MovieBooking.Application.service;

import com.example.MovieBooking.Application.dto.ShowDto;
import com.example.MovieBooking.Application.entity.Show;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface ShowService {

    public Show createShow(ShowDto showDto);
    public List<Show> getAllShows();
    public List<Show> getShowByMovie(Long movieId);
    public List<Show> getShowByTheater(Long theaterId);
    public Show updateShow(Long id, ShowDto showDto);
    public void deleteShow(Long id);
}
