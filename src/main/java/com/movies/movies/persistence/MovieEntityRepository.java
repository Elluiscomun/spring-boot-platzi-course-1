package com.movies.movies.persistence;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.movies.movies.domain.dto.MovieDto;
import com.movies.movies.domain.dto.UpdateMovieDto;
import com.movies.movies.domain.exception.MovieAlreadyExistsException;
import com.movies.movies.domain.repository.MovieRepository;
import com.movies.movies.persistence.crud.CrudMovieEntity;
import com.movies.movies.persistence.entity.MovieEntity;
import com.movies.movies.persistence.mapper.MovieMapper;

@Repository
public class MovieEntityRepository implements MovieRepository {
    private final CrudMovieEntity crudMovieEntity;
    private final MovieMapper movieMapper;

    public MovieEntityRepository(CrudMovieEntity crudMovieEntity, MovieMapper movieMapper) {
        this.crudMovieEntity = crudMovieEntity;
        this.movieMapper = movieMapper;
    }

    @Override
    public List<MovieDto> getAll() {
        return movieMapper.toDTO(this.crudMovieEntity.findAll());
    }

    @Override
    public MovieDto getById(long id) {
        MovieEntity movieEntity = this.crudMovieEntity.findById(id).orElse(null);
        return  this.movieMapper.toDTO(movieEntity);
    }

    @Override
    public MovieDto save(MovieDto movieDto) {
        if(this.crudMovieEntity.findFirstByTitulo(movieDto.title()) != null) {
            throw new MovieAlreadyExistsException(movieDto.title());
        }

        MovieEntity movieEntity = this.movieMapper.toEntity(movieDto);
        movieEntity.setEstado("D");
        
        return this.movieMapper.toDTO(this.crudMovieEntity.save(movieEntity));
    }

    @Override 
    public MovieDto update(long id, UpdateMovieDto updateMovieDto){
        MovieEntity movieEntity = this.crudMovieEntity.findById(id).orElse(null);
        if(movieEntity == null) return null;

        this.movieMapper.updateMovieEntityFromDTO(updateMovieDto, movieEntity);

        return  this.movieMapper.toDTO(this.crudMovieEntity.save(movieEntity));
    }

    @Override
    public void delete(long id){
        this.crudMovieEntity.deleteById(id);
    }

}
