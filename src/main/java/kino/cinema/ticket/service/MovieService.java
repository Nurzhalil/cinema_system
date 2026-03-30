package kino.cinema.ticket.service;

import kino.cinema.ticket.entity.Cinema;
import kino.cinema.ticket.entity.Movie;
import kino.cinema.ticket.repository.CinemaRepository;
import kino.cinema.ticket.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;



    /**
     * Получение списка фильмов для конкретного кинотеатра.
     *
     * @param cinemaId ID кинотеатра
     * @return Список фильмов
     */

    public List<Movie> getMoviesByCinemaId(Long cinemaId) {
        return movieRepository.findByCinemaId(cinemaId);
    }

    public Movie findById(Long id) {
        return movieRepository.findById(id).orElseThrow(() -> new RuntimeException("Movie not found"));
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // Метод для получения фильма по ID
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElseThrow(() -> new RuntimeException("Movie not found with id " + id));
    }

    // Метод для сохранения фильма
    // Метод для обновления фильма
    public Movie updateMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    // Метод для удаления фильма
    public void deleteMovieById(Long id) {
        movieRepository.deleteById(id);
    }
    public List<Movie> findByCinemaId(Long cinemaId) {
        return movieRepository.findByCinemaId(cinemaId); // Найти фильмы по кинотеатру
    }





    public void save(Movie movie) {
    movieRepository.save(movie); // Сохраняем фильм в базу данных
}
}
