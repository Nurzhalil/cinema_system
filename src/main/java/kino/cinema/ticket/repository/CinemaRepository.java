package kino.cinema.ticket.repository;

import kino.cinema.ticket.entity.Cinema;
import kino.cinema.ticket.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CinemaRepository extends JpaRepository<Cinema, Long> {
//    List<Cinema> findMoviesByCinemaId(Long cinemaId); // Исправленный метод
}
