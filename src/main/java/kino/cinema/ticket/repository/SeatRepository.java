package kino.cinema.ticket.repository;

import kino.cinema.ticket.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByHallIdAndIsReservedFalse(Long hallId); // Найти доступные места для зала
}
