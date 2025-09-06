package com.example.MovieBooking.Application.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MovieDto {

    private String name;
    private String description;
    private String category;
    private Integer duration;
    private LocalDate releaseDate;
    private String language;
}
