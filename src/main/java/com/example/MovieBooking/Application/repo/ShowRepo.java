package com.example.MovieBooking.Application.repo;

import com.example.MovieBooking.Application.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShowRepo extends JpaRepository<Show, Long> {
    Optional<List<Show>> findByMovieId(Long movieId);

    Optional<List<Show>> findByTheaterId(Long theaterId);
}
