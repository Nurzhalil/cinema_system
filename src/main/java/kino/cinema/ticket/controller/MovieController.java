package kino.cinema.ticket.controller;

import kino.cinema.ticket.entity.Cinema;
import kino.cinema.ticket.entity.Movie;
import kino.cinema.ticket.entity.Session;
import kino.cinema.ticket.service.MovieService;
import kino.cinema.ticket.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/cinema")
public class MovieController {

    @Autowired
    private MovieService movieService;


    private final SessionService sessionService;

    @Autowired
    public MovieController(SessionService sessionService){
        this.sessionService = sessionService;
    }


    @GetMapping("/{cinemaId}/movies")
    public String getMoviesByCinema(@PathVariable("cinemaId") Long cinemaId, Model model) {
        // Получаем список фильмов, связанных с указанным кинотеатром
        List<Movie> movies = movieService.findByCinemaId(cinemaId);

        // Если список фильмов пустой, добавляем сообщение об ошибке
        if (movies == null || movies.isEmpty()) {
            model.addAttribute("error", "No movies found for the specified cinema.");
        } else {
            model.addAttribute("movies", movies);
        }

        // Возвращаем название представления
        return "movies"; // Имя шаблона представления (например, movies.html)
    }


    @GetMapping("/movies/{id}")
    public String getMovieDetails(@PathVariable("id") Long id, Model model) {
        Movie movie = movieService.findById(id); // Метод для получения фильма по ID
        if (movie == null) {
            model.addAttribute("error", "Movie not found.");
            return "error"; // Шаблон страницы ошибки
        }

        Cinema cinema = movie.getCinema();
        List<Session> sessions = sessionService.findBySessionId(id); // Используем метод

        model.addAttribute("movie", movie);
        model.addAttribute("cinema", cinema); // Передаём cinemaId в модель
        model.addAttribute("sessions", sessions);  // Передаём сессии в модель
        return "movie-details"; // Имя шаблона для деталей фильма
    }



//    @PostMapping("/tickets/buy/{sessionId}")
//    public String buyTicket(@PathVariable("sessionId") Long sessionId, Model model) {
//        // Логика покупки билета
//        Ticket ticket = ticketService.createTicketForSession(sessionId);
//        model.addAttribute("message", "Ticket purchased successfully!");
//        return "redirect:/movies"; // После покупки можно перенаправить на список фильмов или другое место
//    }




}
