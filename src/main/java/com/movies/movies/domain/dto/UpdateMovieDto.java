package com.movies.movies.domain.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

public record UpdateMovieDto(
    @NotBlank(message = "El titulo es obligatorio")
    String title,
    
    @PastOrPresent(message = "La fecha de lanzamiento deve ser anterior a la actual")
    LocalDate releaseDate,

    @Min(value = 0, message = "El raiting no puede ser menor a 0")
    @Max(value = 5, message = "El raiting no puede ser mayor a 5")
    Double rating
) {

}
