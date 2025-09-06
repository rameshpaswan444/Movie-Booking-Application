package com.example.MovieBooking.Application.controller;

import com.example.MovieBooking.Application.dto.TheaterDto;
import com.example.MovieBooking.Application.entity.Theater;
import com.example.MovieBooking.Application.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theater")
public class TheaterController {

    @Autowired
    private TheaterService theaterService;


    @PostMapping("/addTheater")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Theater> addTheater(@RequestBody TheaterDto theaterDto){
        return ResponseEntity.ok(theaterService.addTheater(theaterDto));

    }

    @GetMapping("/getTheaterByLocation")
    public ResponseEntity<List<Theater>> getTheaterByLocation(@RequestParam String location){
        return ResponseEntity.ok(theaterService.getTheaterByLocation(location));

    }

    @PutMapping("/updateTheater/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Theater> updateTheater(@PathVariable Long id, @RequestBody TheaterDto theaterDto){
        return ResponseEntity.ok(theaterService.updateTheater(id,theaterDto));

    }

    @DeleteMapping("/deleteTheater/{id}")
    public ResponseEntity<Void> deleteTheater(@PathVariable Long id){
        theaterService.deleteTheater(id);
        return ResponseEntity.ok().build();


    }
}
