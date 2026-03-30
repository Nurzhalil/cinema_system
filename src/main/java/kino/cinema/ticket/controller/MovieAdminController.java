package kino.cinema.ticket.controller;

import jakarta.servlet.http.HttpSession;
import kino.cinema.ticket.entity.Cinema;
import kino.cinema.ticket.entity.Hall;
import kino.cinema.ticket.entity.Movie;
import kino.cinema.ticket.entity.Session;
import kino.cinema.ticket.repository.CinemaRepository;
import kino.cinema.ticket.repository.HallRepository;
import kino.cinema.ticket.repository.MovieRepository;
import kino.cinema.ticket.repository.SessionRepository;
import kino.cinema.ticket.service.CinemaService;
import kino.cinema.ticket.service.HallService;
import kino.cinema.ticket.service.MovieService;
import kino.cinema.ticket.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.sql.Date;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Controller
public class MovieAdminController {


    private final MovieService movieService;
    private final CinemaRepository cinemaRepository;
    private final CinemaService cinemaService;
    private final HallRepository hallRepository;
    private final SessionRepository sessionRepository;
    private final MovieRepository movieRepository;
    private final HallService hallService;
    private final SessionService sessionService;


    @Autowired
    public MovieAdminController(MovieService movieService,CinemaRepository cinemaRepository,CinemaService cinemaService,HallRepository hallRepository,SessionRepository sessionRepository, MovieRepository movieRepository, HallService hallService,SessionService sessionService) {
        this.movieService = movieService;
        this.cinemaRepository = cinemaRepository;
        this.cinemaService = cinemaService;
        this.hallRepository = hallRepository;
        this.sessionRepository = sessionRepository;
        this.movieRepository = movieRepository;
        this.hallService = hallService;
        this.sessionService = sessionService;

    }

    // Метод для получения списка фильмов
    @GetMapping("/admin/{cinemaId}")
    public String getMoviesPage(@PathVariable Long cinemaId, Model model) {
        List<Movie> movies = movieService.getMoviesByCinemaId(cinemaId);
        model.addAttribute("movies", movies);
        model.addAttribute("cinemaId", cinemaId); // Передаем ID кинотеатра в модель
        return "admin"; // Шаблон admin.html
    }


//     Метод для отображения списка фильмов
     @GetMapping("/movie-admin/movies/{cinemaId}")
     public String viewMovies(@PathVariable Long cinemaId, Model model) {
          List<Movie> movies = movieService.getMoviesByCinemaId(cinemaId); // Метод для фильтрации фильмов по кинотеатру
          model.addAttribute("movies", movies);
          return "viewMovies"; // Шаблон для отображения списка фильмов
    }


//     Метод для отображения формы добавления нового фильма
//    @GetMapping("/movie-admin/movies/add")
//    public String getMoviesPageGwt(@PathVariable Long cinemaId, Model model) {
//        List<Movie> movies = movieService.getMoviesByCinemaId(cinemaId);
//        model.addAttribute("movies", movies);
//        model.addAttribute("cinemaId", cinemaId);
//        return "addMovieForm"; // Шаблон формы для добавления нового фильма
//    }

    @PostMapping("/admin/add-movie")
    public String addMovie(@ModelAttribute Movie movie, @RequestParam Long cinemaId) {
        Cinema cinema = cinemaService.findById(cinemaId); // Получаем кинотеатр по ID
        movie.setCinema(cinema); // Устанавливаем связь с кинотеатром
        movieService.save(movie); // Сохраняем фильм
        return "redirect:/admin/" + cinemaId; // Перенаправляем обратно на страницу кинотеатра
    }

    @GetMapping("/movie-admin/movies/edit/{id}")
    public String showEditMovieForm(@PathVariable Long id, Model model) {
        Movie movie = movieService.findById(id);  // Найти фильм по id
        model.addAttribute("movie", movie);       // Передаем фильм в модель
        // Передаем список всех кинотеатров
        return "editMovieForm";          // Название представления (например, edit-movie.html)
    }


    // Метод для отображения формы редактирования фильма
    @PostMapping("/movie-admin/movies/edit/{id}")
    public String editMovie(@ModelAttribute Movie movie, @RequestParam Long cinemaId) {
        // Получение кинотеатра по ID
        Cinema cinema = cinemaService.findById(cinemaId);

        // Устанавливаем связь между фильмом и кинотеатром
        movie.setCinema(cinema);

        // Сохранение изменений фильма
        movieService.save(movie);

        // Перенаправление на страницу со списком фильмов
        return "redirect:/movie-admin/movies";
    }



    // Метод для обработки формы редактирования фильма
    @PostMapping("/movie-admin/movies/edit{id}")
    public String editMovie(@ModelAttribute Movie movie) {
        movieService.updateMovie(movie);
        return "redirect:/movie-admin/movies"; // Перенаправление на страницу со списком фильмов
    }

    // Метод для удаления фильма
    @GetMapping("/movie-admin/movies/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        movieService.deleteMovieById(id);
        return "redirect:/movie-admin/movies"; // Перенаправление на страницу со списком фильмов
    }

    // Форма для добавления зала
    @GetMapping("/admin/{cinemaId}/halls")
    public String createHallForm(@PathVariable Long cinemaId, Model model) {
        List<Hall> halls = hallService.findByCinemaId(cinemaId);
        model.addAttribute("hall", new Hall());
        model.addAttribute("cinemaId", cinemaId);
        model.addAttribute("cinemaId", cinemaId);
        model.addAttribute("halls", halls);
        return "create-hall"; // Шаблон для добавления зала
    }

    @PostMapping("/admin/{cinemaId}/halls/{hallId}/delete")
    public String deleteHall(@PathVariable Long cinemaId, @PathVariable Long hallId) {
        hallService.deleteHall(hallId); // Удаляем зал
        return "redirect:/admin/" + cinemaId + "/halls";
    }


    // Обработка добавления зала
    @PostMapping("/admin/{cinemaId}/halls")
    public String createHall(@PathVariable Long cinemaId, @ModelAttribute Hall hall) {
        Cinema cinema = cinemaRepository.findById(cinemaId)
                .orElseThrow(() -> new RuntimeException("Cinema not found"));
        hall.setCinema(cinema);
        hallRepository.save(hall);
        return "redirect:/admin/" + cinemaId + "/halls"; // Возврат к панели кинотеатра
    }

    // Форма для добавления сеанса
//    @GetMapping("/admin/{cinemaId}/sessions/add")
//    public String showAddSessionForm(@PathVariable("cinemaId") Long cinemaId, Model model) {
//        List<Movie> movies = movieService.findMoviesByCinemaId(cinemaId);
//        List<Hall> halls = hallService.findHallsByCinemaId(cinemaId);
//
//        model.addAttribute("cinemaId", cinemaId);
//        model.addAttribute("movies", movies);
//        model.addAttribute("halls", halls);
//
//        return "add-session"; // Шаблон для добавления сеанса
//    }
//
//
//    // Обработка добавления сеанса
//    @PostMapping("/admin/{cinemaId}/sessions/add")
//    public String addSession(
//            @PathVariable("cinemaId") Long cinemaId,
//            @RequestParam("movieId") Long movieId,
//            @RequestParam("hallId") Long hallId,
//            @RequestParam("startTime") LocalDateTime startTime,
//            Model model) {
//
//        // Проверка на наличие пересечений сеансов
//        boolean isConflict = sessionService.isSessionConflict(hallId, startTime);
//        if (isConflict) {
//            model.addAttribute("error", "There is already a session in this hall at the selected time.");
//            return "add-session"; // Возвращаемся на форму с ошибкой
//        }
//
//        // Создаем новый сеанс
//        sessionService.createSession(movieId, hallId, startTime);
//
//        return "redirect:/admin/" + cinemaId + "/sessions"; // Перенаправление на список сеансов
//    }

}