package kino.cinema.ticket.controller;

import kino.cinema.ticket.entity.Cinema;
import kino.cinema.ticket.service.CinemaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MainController {

    private final CinemaService cinemaService;

    public MainController(CinemaService cinemaService){
        this.cinemaService = cinemaService;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Cinema> cinemas = cinemaService.findAll(); // Пример метода для получения списка кинотеатров
        model.addAttribute("cinemas", cinemas);
        return "home";
    }
}
