package kino.cinema.ticket.controller;

import kino.cinema.ticket.entity.Seat;
import kino.cinema.ticket.entity.Ticket;
import kino.cinema.ticket.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/tickets")
public class TicketController {
    private final TicketService ticketService;

    // Страница выбора мест
    @GetMapping("/choose-seat/purchase/{hallId}")
    public String chooseSeat(@PathVariable Long hallId, Model model) {
        List<Seat> availableSeats = ticketService.getAvailableSeats(hallId);
        model.addAttribute("availableSeats", availableSeats);
        model.addAttribute("hallId", hallId);
        return "choose-seat"; // Имя HTML шаблона
    }

    @PostMapping("/choose-seat/{hallId}")
    public String purchaseTicket(@RequestParam Long hallId,
                                 @RequestParam Long seatId,
                                 @RequestParam Long sessionId,
                                 @RequestParam String buyerName,
                                 @RequestParam String buyerEmail,
                                 RedirectAttributes redirectAttributes) {
        try {
            // Покупка билета через сервис
            Ticket ticket = ticketService.purchaseTicket(seatId, sessionId, buyerName, buyerEmail);

            // Добавление успешного сообщения
            redirectAttributes.addFlashAttribute("success", "Билет успешно куплен! Номер билета: " + ticket.getId());
            return "redirect:/success"; // Редирект на страницу успеха
        } catch (RuntimeException e) {
            // Обработка ошибок
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/choose-seat/" + hallId; // Вернуться на страницу выбора мест
        }
    }


    // Обработка покупки билета
    @PostMapping("/choose-seat/purchase")
    public String purchaseTicket(@RequestParam Long seatId,
                                 @RequestParam Long sessionId,
                                 @RequestParam String buyerName,
                                 @RequestParam String buyerEmail,
                                 RedirectAttributes redirectAttributes) {
        try {
            Ticket ticket = ticketService.purchaseTicket(seatId, sessionId, buyerName, buyerEmail);
            redirectAttributes.addFlashAttribute("success", "Билет успешно куплен! ID: " + ticket.getId());
            return "redirect:/success";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/error";
        }
    }
}
