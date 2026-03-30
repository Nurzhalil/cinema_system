package kino.cinema.ticket.dto;

import lombok.Data;

@Data
public class UserDTO {
    private String username;
    private String email;
    
    public UserDTO(String username, String email){
        this.username = username;
        this.email = email;
    }
}
