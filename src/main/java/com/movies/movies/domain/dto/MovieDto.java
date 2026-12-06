package com.movies.movies.domain.dto;

import java.time.LocalDate;

import com.movies.movies.domain.Genre;

public record MovieDto(
    Long id,
    String title,
    Integer duration,
    Genre genre,
    LocalDate releaseDate,
    Double rating
) {

}
