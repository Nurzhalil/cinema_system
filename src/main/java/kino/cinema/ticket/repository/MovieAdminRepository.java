package kino.cinema.ticket.repository;

import kino.cinema.ticket.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieAdminRepository extends JpaRepository<Admin, Long> {
    Admin findByEmail(String email);
}
