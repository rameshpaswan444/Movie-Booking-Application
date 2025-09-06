package com.example.MovieBooking.Application.service;

import com.example.MovieBooking.Application.dto.TheaterDto;
import com.example.MovieBooking.Application.entity.Theater;
import org.apache.catalina.LifecycleState;

import java.util.List;

public interface TheaterService {

    public Theater addTheater(TheaterDto theaterDto);
    public List<Theater> getTheaterByLocation(String location);
    public Theater updateTheater(Long id, TheaterDto theaterDto);
    public void deleteTheater(Long id);
}
