package com.movies.movies.persistence.mapper;

import com.movies.movies.domain.Genre;

import jakarta.inject.Named;

public class GenreMapper {

    @Named("stringToGenre")
    public static Genre stringToGenre(String genre) {
        if (genre == null) return null;

        return switch (genre.toUpperCase()) {
            case "ACTION", "ACCION" -> Genre.ACTION;
            case "ANIMATION", "ANIMADA" -> Genre.ANIMATION;
            case "COMEDY" -> Genre.COMEDY;
            case "DRAMA" -> Genre.DRAMA;
            case "HORROR", "TERROR" -> Genre.HORROR;
            case "ROMANCE" -> Genre.ROMANCE;
            case "SCIENCE_FICTION", "CIENCIA_FICCION" -> Genre.SCIENCE_FICTION;
            default -> throw new IllegalArgumentException("Unknown genre: " + genre);
        };
    }


    @Named ("genreToString")
    public static String genreToString(Genre genre) {
        if (genre == null) return null;

        return switch (genre) {
            case ACTION -> "ACCION";
            case COMEDY -> "COMEDY";
            case DRAMA -> "DRAMA";
            case HORROR -> "TERROR";
            case ROMANCE -> "ROMANCE";
            case SCIENCE_FICTION -> "CIENCIA_FICCION";
            case ANIMATION -> "ANIMADA";
            default -> throw new IllegalArgumentException("Unknown genre: " + genre);
        };
    }
}
