package com.example.MovieBooking.Application.controller;

import com.example.MovieBooking.Application.dto.ShowDto;
import com.example.MovieBooking.Application.entity.Show;
import com.example.MovieBooking.Application.service.ShowService;
import jdk.dynalink.linker.LinkerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/show")
public class ShowController {

    @Autowired
    private ShowService showService;

    @PostMapping("/createShow")
    public ResponseEntity<Show> createShow(@RequestBody ShowDto showDto) {
        return ResponseEntity.ok(showService.createShow(showDto));
    }

    @GetMapping("/getAllShow")
    public ResponseEntity<List<Show>> getAllShows() {
        return ResponseEntity.ok(showService.getAllShows());
    }

    @GetMapping("/getShowByMovie/{id}")
    public ResponseEntity<List<Show>> getShowByMovie(@PathVariable Long id) {
        return ResponseEntity.ok(showService.getShowByMovie(id));
    }

    @GetMapping("/getShowByTheater/{id}")
    public ResponseEntity<List<Show>> getShowByTheater(@PathVariable Long id) {
        return ResponseEntity.ok(showService.getShowByTheater(id));

    }
    @PutMapping("/updateShow/{id}")
    public ResponseEntity<Show> updateShow(@PathVariable Long id, @RequestBody ShowDto showDto){
        return ResponseEntity.ok(showService.updateShow(id, showDto));

    }
    @DeleteMapping("/deleteShow/{id}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long id){
        showService.deleteShow(id);
        return ResponseEntity.ok().build();
    }
}
