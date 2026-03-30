package kino.cinema.ticket.dto;

import lombok.Data;

@Data
public class AdminDTO {

    private String email;
    private Long cinemaId;
    private boolean isSuperAdmin;

    public AdminDTO(String email, Long cinemaId, boolean isSuperAdmin) {
        this.email = email;
        this.cinemaId = cinemaId;
        this.isSuperAdmin = isSuperAdmin;
    }
}
