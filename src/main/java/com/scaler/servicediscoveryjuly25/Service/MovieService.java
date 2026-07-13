package com.scaler.servicediscoveryjuly25.Service;


import com.scaler.servicediscoveryjuly25.Entity.Movie;
import com.scaler.servicediscoveryjuly25.Repository.MovieRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    public Movie save(Movie movie) {
        return repository.save(movie);
    }

    public List<Movie> getAll() {
        return repository.findAll();
    }
    @Cacheable(value = "movies", key = "#id")
    public Optional<Movie> getById(Long id) {

        System.out.println("Fetching Movie From Database...");

        return repository.findById(id);
    }

    public Movie update(Long id, Movie movie) {
        Movie existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        existing.setName(movie.getName());
        existing.setDirector(movie.getDirector());
        existing.setReleaseYear(movie.getReleaseYear());


        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}