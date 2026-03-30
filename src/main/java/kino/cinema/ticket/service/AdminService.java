package kino.cinema.ticket.service;

import kino.cinema.ticket.dto.AdminDTO;
import kino.cinema.ticket.dto.UserDTO;
import kino.cinema.ticket.entity.Admin;
import kino.cinema.ticket.entity.Movie;
import kino.cinema.ticket.entity.User;
import kino.cinema.ticket.repository.AdminRepository;
import kino.cinema.ticket.repository.CinemaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final CinemaRepository cinemaRepository;

    public AdminService(AdminRepository adminRepository, CinemaRepository cinemaRepository) {
        this.adminRepository = adminRepository;
        this.cinemaRepository = cinemaRepository;
    }

    public List<AdminDTO> getAllAdmin() {
        List<Admin> admins = adminRepository.findAll();

        List<AdminDTO> adminDTOs = new ArrayList<>();
        for (Admin admin : admins) {
            Long cinemaId = (admin.getCinema() != null) ? Long.valueOf(admin.getCinema().getId()) : 0;
            AdminDTO adminDTO = new AdminDTO(admin.getEmail(), cinemaId, admin.isSuperAdmin());
            adminDTOs.add(adminDTO);
        }

        return adminDTOs;
    }



}
