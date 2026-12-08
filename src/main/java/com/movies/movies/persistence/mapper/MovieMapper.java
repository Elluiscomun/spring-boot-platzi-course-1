package com.movies.movies.persistence.mapper;

import java.util.List;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.movies.movies.domain.dto.MovieDto;
import com.movies.movies.domain.dto.UpdateMovieDto;
import com.movies.movies.persistence.entity.MovieEntity;

@Mapper(componentModel = "spring", uses = {GenreMapper.class})
public interface MovieMapper {

    @Mapping(source = "titulo", target = "title")
    @Mapping(source = "duracion", target = "duration")
    @Mapping(source = "genero", target = "genre", qualifiedByName = "stringToGenre")
    @Mapping(source = "fechaEstreno", target = "releaseDate")
    @Mapping(source = "clasificacion", target = "rating")
    MovieDto toDTO(MovieEntity movieEntity);
    List<MovieDto> toDTO(Iterable<MovieEntity> movieEntities);
    
    @InheritInverseConfiguration 
    @Mapping(source = "genre", target = "genero", qualifiedByName = "genreToString")
    MovieEntity toEntity(MovieDto dto);

    @Mapping(target = "titulo", source = "title")
    @Mapping(target = "fechaEstreno", source = "releaseDate")
    @Mapping(target = "clasificacion", source = "rating")
    void updateMovieEntityFromDTO(UpdateMovieDto updateMovieDto,@MappingTarget MovieEntity movieEntity);
}
