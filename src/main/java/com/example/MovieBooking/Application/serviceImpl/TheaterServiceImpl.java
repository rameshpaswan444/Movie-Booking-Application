package com.example.MovieBooking.Application.serviceImpl;

import com.example.MovieBooking.Application.dto.TheaterDto;
import com.example.MovieBooking.Application.entity.Theater;
import com.example.MovieBooking.Application.repo.TheaterRepo;
import com.example.MovieBooking.Application.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TheaterServiceImpl implements TheaterService {

    @Autowired
    private TheaterRepo theaterRepo;
    
@Override
public Theater addTheater(TheaterDto theaterDto) {
    Theater theater = new Theater();
    theater.setTheaterName(theaterDto.getTheaterName());
    theater.setTheaterLocation(theaterDto.getTheaterLocation());
    theater.setTheaterCapacity(theaterDto.getTheaterCapacity());
    theater.setTheaterScreenType(theaterDto.getTheaterScreenType());

    return theaterRepo.save(theater);
}

    @Override
    public List<Theater> getTheaterByLocation(String location) {
        Optional<List<Theater>> list = theaterRepo.findByTheaterLocation(location);
        if (list.isPresent()){
            return list.get();
        }
        else throw  new RuntimeException("No theaters found for the location" +location);

    }

    @Override
    public Theater updateTheater(Long id, TheaterDto theaterDto) {
        Theater theater = theaterRepo.findById(id).orElseThrow(()->
                new RuntimeException("No theater found for the id" +id));

        theater.setTheaterName(theaterDto.getTheaterName());
        theater.setTheaterLocation(theaterDto.getTheaterLocation());
        theater.setTheaterCapacity(theaterDto.getTheaterCapacity());
        theater.setTheaterScreenType(theaterDto.getTheaterScreenType());

        return theaterRepo.save(theater);
    }

    @Override
    public void deleteTheater(Long id) {
        theaterRepo.deleteById(id);
    }
}
