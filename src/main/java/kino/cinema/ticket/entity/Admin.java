package kino.cinema.ticket.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.Data;



@Data
@Entity
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, length = 50)
    private String email;

    @Column(nullable = false)
    private String password;

    @ManyToOne
    @JoinColumn(name = "cinema_id")
    private Cinema cinema;

    @Column(nullable = false)
    private boolean isSuperAdmin;

}
