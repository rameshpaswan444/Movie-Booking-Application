package com.example.MovieBooking.Application.service;

import com.example.MovieBooking.Application.dto.MovieDto;
import com.example.MovieBooking.Application.entity.Movie;

import java.security.PublicKey;
import java.util.List;

public interface MovieService {

    public Movie addMovie(MovieDto movieDto);
    public List<Movie> getAllMovies();
    public List<Movie>  getMovieByCategory(String category);
    public List<Movie>  getMovieByLanguage(String language);
    public Movie getMovieByTitle(String title);
    public Movie updateMovie(Long id, MovieDto movieDto);
    public void deleteMovie(Long id);


}
