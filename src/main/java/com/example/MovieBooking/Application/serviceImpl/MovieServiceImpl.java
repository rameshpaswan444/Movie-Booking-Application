package com.example.MovieBooking.Application.serviceImpl;

import com.example.MovieBooking.Application.dto.MovieDto;
import com.example.MovieBooking.Application.entity.Movie;
import com.example.MovieBooking.Application.repo.MovieRepo;
import com.example.MovieBooking.Application.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepo movieRepo;

    @Override
    public Movie addMovie(MovieDto movieDto) {
        Movie movie = new Movie();
        movie.setName(movieDto.getName());
        movie.setDescription(movieDto.getDescription());
        movie.setCategory(movieDto.getCategory());
        movie.setReleaseDate(movieDto.getReleaseDate());
        movie.setDuration(movieDto.getDuration());
        movie.setLanguage(movieDto.getLanguage());

        return movieRepo.save(movie);
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieRepo.findAll();
    }

    @Override
    public List<Movie> getMovieByCategory(String category) {
        Optional<List<Movie>> list =  movieRepo.findByCategory(category);

        if(list.isPresent()){
            return  list.get();
        }
        else throw new  RuntimeException("No movies found...!!"+category);
    }

    @Override
    public List<Movie> getMovieByLanguage(String language) {
        Optional<List<Movie>> list =  movieRepo.findByLanguage(language);

        if(list.isPresent()){
            return  list.get();
        }
        else throw new  RuntimeException("No movies found...!!"+language);
    }

    @Override
    public Movie getMovieByTitle(String title) {
        Optional<Movie>list = movieRepo.findByName(title);
        if(list.isPresent()){
            return (Movie) list.get();
        }
        else throw new  RuntimeException("No movies found...!!"+title);
    }

    @Override
    public Movie updateMovie(Long id, MovieDto movieDto) {
        Movie movie = movieRepo.findById(id).orElseThrow(()->new RuntimeException("No movie found for the id" +id));

        movie.setName(movieDto.getName());
        movie.setDescription(movieDto.getDescription());
        movie.setCategory(movieDto.getCategory());
        movie.setDuration(movieDto.getDuration());
        movie.setLanguage(movieDto.getLanguage());

        return movieRepo.save(movie);
    }

    @Override
    public void deleteMovie(Long id) {
        movieRepo.deleteById(id);
    }

}
