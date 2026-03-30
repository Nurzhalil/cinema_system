package kino.cinema.ticket.service;

import kino.cinema.ticket.entity.Seat;
import kino.cinema.ticket.entity.Session;
import kino.cinema.ticket.entity.Ticket;
import kino.cinema.ticket.repository.SeatRepository;
import kino.cinema.ticket.repository.SessionRepository;
import kino.cinema.ticket.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;
    private final SeatRepository seatRepository;
    private final SessionRepository sessionRepository;

    public List<Seat> getAvailableSeats(Long hallId) {
        return seatRepository.findByHallIdAndIsReservedFalse(hallId);
    }

    public Ticket purchaseTicket(Long seatId, Long sessionId, String buyerName, String buyerEmail) {
        // Найти место
        Seat seat = seatRepository.findById(seatId)
                .orElseThrow(() -> new RuntimeException("Место не найдено"));

        if (seat.isReserved()) {
            throw new RuntimeException("Место уже зарезервировано");
        }

        // Найти сеанс
        Session session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Сеанс не найден"));

        // Забронировать место
        seat.setReserved(true);
        seatRepository.save(seat);

        // Создать билет
        Ticket ticket = new Ticket();
        ticket.setSeat(seat);
        ticket.setSession(session);
        ticket.setBuyerName(buyerName);
        ticket.setBuyerEmail(buyerEmail);
        ticket.setPurchaseDate(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }
}


