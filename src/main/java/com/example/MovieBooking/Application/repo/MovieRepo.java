package com.example.MovieBooking.Application.repo;

import com.example.MovieBooking.Application.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MovieRepo extends JpaRepository<Movie, Long> {

    Optional<List<Movie>> findByCategory(String category);
    Optional<List<Movie>> findByLanguage(String language);
    Optional<Movie> findByName(String title);


}
