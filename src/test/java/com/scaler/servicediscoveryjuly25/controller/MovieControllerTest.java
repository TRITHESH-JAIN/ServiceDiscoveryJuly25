package com.scaler.servicediscoveryjuly25.controller;

import com.scaler.servicediscoveryjuly25.Entity.Movie;
import com.scaler.servicediscoveryjuly25.Service.MovieService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MovieControllerTest {
    @Mock
    private MovieService service;

    @InjectMocks
    private MovieController controller;
    @Test
    void save() {

        // Arrange
        Movie movie = new Movie();
        movie.setId(1L);
        movie.setName("Bahubali");
        movie.setDirector("Rajamouli");
        movie.setReleaseYear(2015);

        when(service.save(any(Movie.class))).thenReturn(movie);

        // Act
        ResponseEntity<Movie> response = controller.save12(movie);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(movie, response.getBody());

        verify(service).save(any(Movie.class));
    }

    @Test
    void getAll() {

        // Arrange
        Movie movie1 = new Movie();
        movie1.setId(1L);
        movie1.setName("Bahubali");
        movie1.setDirector("Rajamouli");
        movie1.setReleaseYear(2015);

        Movie movie2 = new Movie();
        movie2.setId(2L);
        movie2.setName("KGF");
        movie2.setDirector("Prashanth Neel");
        movie2.setReleaseYear(2018);

        List<Movie> movies = Arrays.asList(movie1, movie2);

        when(service.getAll()).thenReturn(movies);

        // Act
        ResponseEntity<List<Movie>> response = controller.getAll();

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        assertEquals("Bahubali", response.getBody().get(0).getName());
        assertEquals("KGF", response.getBody().get(1).getName());

        verify(service).getAll();
    }

    @Test
    void getById() {
    }

    @Test
    void update() {
    }

    @Test
    void delete() {
    }
}