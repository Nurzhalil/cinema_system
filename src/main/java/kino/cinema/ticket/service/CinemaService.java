package kino.cinema.ticket.service;

import kino.cinema.ticket.entity.Cinema;
import kino.cinema.ticket.repository.CinemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CinemaService {

    @Autowired
    private CinemaRepository cinemaRepository;

    public Cinema findById(Long id) {
        return cinemaRepository.findById(id).orElse(null);
    }

    public List<Cinema> findAll() {
        return cinemaRepository.findAll();
    }


}

