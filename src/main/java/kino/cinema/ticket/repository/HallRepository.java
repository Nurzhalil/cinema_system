package kino.cinema.ticket.repository;

import kino.cinema.ticket.entity.Hall;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HallRepository extends JpaRepository<Hall, Long> {
    List<Hall> findByCinemaId(Long cinemaId); // Метод для получения залов кинотеатра
}

 // Метод для получения сеансов фильма

