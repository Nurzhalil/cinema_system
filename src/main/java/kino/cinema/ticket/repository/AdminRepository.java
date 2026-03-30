package kino.cinema.ticket.repository;

import kino.cinema.ticket.entity.Admin;
import kino.cinema.ticket.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByEmail(String email);
}
