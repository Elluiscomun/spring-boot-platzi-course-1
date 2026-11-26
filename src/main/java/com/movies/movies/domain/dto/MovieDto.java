package com.movies.movies.domain.dto;

import java.time.LocalDate;

import com.movies.movies.domain.Genre;

public record MovieDto(
    String title,
    Integer duration,
    Genre genere,
    LocalDate releaseDate,
    Double rating
) {

}
