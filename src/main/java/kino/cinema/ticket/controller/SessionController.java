package kino.cinema.ticket.controller;

import kino.cinema.ticket.service.SessionService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @GetMapping("/admin/{cinemaId}/sessions")
    public String showSessionPage(@PathVariable Long cinemaId, Model model) {
        model.addAttribute("movies", sessionService.getMoviesByCinemaId(cinemaId));
        model.addAttribute("halls", sessionService.getHallsByCinemaId(cinemaId));
        model.addAttribute("cinemaId", cinemaId);
        return "add-session"; // Переход к соответствующему HTML-файлу
    }


    @PostMapping("/admin/{cinemaId}/sessions")
    public ResponseEntity<String> createSession(
            @RequestParam Long movieId,
            @RequestParam Long hallId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime time) {
        try {
            sessionService.createSession(movieId, hallId, data, time);
            return ResponseEntity.ok("Session created successfully");
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
