package kino.cinema.ticket.controller;

import kino.cinema.ticket.entity.Cinema;
import kino.cinema.ticket.repository.CinemaRepository;
import kino.cinema.ticket.service.CinemaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class CinemaController {

    private final CinemaRepository cinemaRepository;
    private final CinemaService cinemaService;

    public CinemaController(CinemaRepository cinemaRepository,CinemaService cinemaService){
        this.cinemaRepository = cinemaRepository;
        this.cinemaService = cinemaService;
    }

    @GetMapping("/superadmin/cinemas")
    public String showCinemas(Model model) {
        model.addAttribute("cinemas", cinemaRepository.findAll());
        return "cinemas";
    }



    @PostMapping("/superadmin/add-cinema")
    public String addCinema(String name, String address) {
        Cinema cinema = new Cinema();
        cinema.setName(name);
        cinema.setAddress(address);
        cinemaRepository.save(cinema);
        return "redirect:/superadmin/cinemas";
    }

    @PostMapping("/superadmin/delete-cinema")
    public String deleteCinema(Long id) {
        cinemaRepository.deleteById(id);
        return "redirect:/superadmin/cinemas";
    }
}
