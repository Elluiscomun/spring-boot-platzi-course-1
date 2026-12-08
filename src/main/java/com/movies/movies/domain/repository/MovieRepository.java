package com.movies.movies.domain.repository;

import java.util.List;

import com.movies.movies.domain.dto.MovieDto;
import com.movies.movies.domain.dto.UpdateMovieDto;

public interface MovieRepository {
    List<MovieDto> getAll();
    MovieDto getById(long id);
    MovieDto save(MovieDto movieDto);
    MovieDto update(long id, UpdateMovieDto updateMovieDto);
    void delete(long id);
}
