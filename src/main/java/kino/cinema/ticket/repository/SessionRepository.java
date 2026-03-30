package kino.cinema.ticket.repository;

import kino.cinema.ticket.entity.Hall;
import kino.cinema.ticket.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Session, Long> {
    List<Session> findByMovieId(Long movie_id);
//    List<Session> findSessionsByHallAndTime(Long hallId, LocalTime time);
    boolean existsByHallAndDataAndTime(Hall hall, LocalDate data, LocalTime time);
    @Query("SELECT s FROM Session s WHERE s.id = :id")
    Optional<Session> findById(@Param("id") Long id);
    @Query("SELECT s FROM Session s WHERE s.id = :id")
    List<Session> findBySessionId(@Param("id") Long id);


}
