package com.movies.movies.domain.dto;

import java.time.LocalDate;

import com.movies.movies.domain.Genre;

public record UpdateMovieDto(
    String title,
    LocalDate releaseDate,
    Double rating
) {

}
