package kino.cinema.ticket.service;

import kino.cinema.ticket.entity.Hall;
import kino.cinema.ticket.entity.Movie;
import kino.cinema.ticket.entity.Session;
import kino.cinema.ticket.repository.HallRepository;
import kino.cinema.ticket.repository.MovieRepository;
import kino.cinema.ticket.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class SessionService {



    private final SessionRepository sessionRepository;
    private final MovieRepository movieRepository;
    private final HallRepository hallRepository;

    public SessionService(SessionRepository sessionRepository, MovieRepository movieRepository, HallRepository hallRepository) {
        this.sessionRepository = sessionRepository;
        this.movieRepository = movieRepository;
        this.hallRepository = hallRepository;
    }




    public void createSession(Long movieId, Long hallId, LocalDate date, LocalTime time) {
        // Проверка на существование фильма
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + movieId));

        // Проверка на существование зала
        Hall hall = hallRepository.findById(hallId)
                .orElseThrow(() -> new RuntimeException("Hall not found with id: " + hallId));

        // Проверка на конфликт времени
        boolean conflictExists = sessionRepository.existsByHallAndDataAndTime(hall, date, time);
        if (conflictExists) {
            throw new RuntimeException("Session conflict: another session is scheduled in this hall at the same time.");
        }

        // Создание нового сеанса
        Session session = new Session();
        session.setMovie(movie);
        session.setHall(hall);
        session.setData(date);
        session.setTime(time);

        // Сохранение в базе
        sessionRepository.save(session);
    }

    public List<Session> findByMovieId(Long movie_id) {
        return sessionRepository.findByMovieId(movie_id);
    }

//    public boolean isSessionConflict(Long hallId, LocalTime time) {
//        // Проверяем, есть ли сеанс в том же зале в указанное время
//        List<Session> sessions = sessionRepository.findSessionsByHallAndTime(hallId, time);
//        return !sessions.isEmpty();
//    }

    public List<Movie> getMoviesByCinemaId(Long cinemaId) {
        return movieRepository.findByCinemaId(cinemaId);
    }

    public List<Hall> getHallsByCinemaId(Long cinemaId) {
        return hallRepository.findByCinemaId(cinemaId);
    }

    public Session findById(Long id) {
        Optional<Session> session = sessionRepository.findById(id);
        return session.orElse(null); // Возвращаем сессию или null, если не найдено
    }

    public List<Session> findBySessionId(Long id) {
        return sessionRepository.findBySessionId(id);
    }




}
