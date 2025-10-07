package com.example.MovieCrud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.MovieCrud.dto.Movie;

public interface MovieRepository  extends JpaRepository<Movie, Long>{

}
