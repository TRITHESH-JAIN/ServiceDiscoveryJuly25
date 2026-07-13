package com.scaler.servicediscoveryjuly25.Repository;

import com.scaler.servicediscoveryjuly25.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
}