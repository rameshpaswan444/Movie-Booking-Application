package com.example.MovieBooking.Application.controller;

import com.example.MovieBooking.Application.dto.MovieDto;
import com.example.MovieBooking.Application.entity.Movie;
import com.example.MovieBooking.Application.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @PostMapping("/addMovie")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Movie> addMovie(@RequestBody MovieDto movieDto){
        return ResponseEntity.ok(movieService.addMovie(movieDto));
    }

    @GetMapping("/getAllMovies")
    public ResponseEntity<List<Movie>> getAllMovies(){
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @GetMapping("/getMovieByCategory")
    public ResponseEntity<List<Movie>>getMovieByCategory(@RequestParam String category){
        return ResponseEntity.ok(movieService.getMovieByCategory(category));
    }

    @GetMapping("/getMovieByLanguage")
    public ResponseEntity<List<Movie>>getMovieByLanguage(@RequestParam String language){
        return ResponseEntity.ok(movieService.getMovieByLanguage(language));
    }

    @GetMapping("/getMovieByTitle")
    public ResponseEntity<Movie> getMovieByTitle(@RequestParam String title){
        return ResponseEntity.ok(movieService.getMovieByTitle(title));
    }

    @PutMapping("/updateMovie/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Movie> updateMovie(@PathVariable Long id, @RequestBody MovieDto movieDto){
        return ResponseEntity.ok(movieService.updateMovie(id,movieDto));
    }

    @DeleteMapping("/deleteMovie/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id){
        movieService.deleteMovie(id);

        return ResponseEntity.ok().build();
    }

}
