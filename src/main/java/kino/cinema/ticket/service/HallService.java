package kino.cinema.ticket.service;

import kino.cinema.ticket.entity.Hall;
import kino.cinema.ticket.repository.HallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HallService {

    @Autowired
    private HallRepository hallRepository;

    public List<Hall> findByCinemaId(Long cinemaId) {
        return hallRepository.findByCinemaId(cinemaId);
    }

    public void addHallToCinema(Long cinemaId, String name) {
        Hall hall = new Hall();
        hall.setName(name);
        hallRepository.save(hall);
    }

    public void deleteHall(Long hallId) {
        hallRepository.deleteById(hallId);
    }
}
