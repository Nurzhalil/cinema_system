package kino.cinema.ticket.controller;

import jakarta.servlet.http.HttpSession;
import kino.cinema.ticket.dto.AdminDTO;
import kino.cinema.ticket.entity.Admin;
import kino.cinema.ticket.repository.AdminRepository;
import kino.cinema.ticket.repository.CinemaRepository;
import kino.cinema.ticket.service.AdminService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class SuperAdminController {

    private final AdminRepository adminRepository;
    private final CinemaRepository cinemaRepository;
    private final AdminService adminService;

    public SuperAdminController(AdminRepository adminRepository, CinemaRepository cinemaRepository, AdminService adminService) {
        this.adminRepository = adminRepository;
        this.cinemaRepository = cinemaRepository;
        this.adminService = adminService;
    }

    @GetMapping("/superadmin")
    public String superAdminPanel(Model model) {
        model.addAttribute("admins", adminRepository.findAll());
        model.addAttribute("cinemas", cinemaRepository.findAll());
        return "superadmin";
    }

    @GetMapping("/admins")
    public String getAdminPage(Model model) {
        List<AdminDTO> admins = adminService.getAllAdmin(); // Обращаемся к сервису для получения всех админов
        model.addAttribute("admins", admins); // Добавляем список админов в модель
        return "admins-test"; // Возвращаем имя представления для отображения
    }



    @GetMapping("/superadmin/admins")
    public String showAdminForm(Model model) {
        model.addAttribute("cinemas", cinemaRepository.findAll());
        return "admins"; // Страница формы добавления администратора
    }


    @PostMapping("/superadmin/admins")
    public String addAdmin(String email, String password, Long cinemaId, boolean isSuperAdmin) {
        Admin admin = new Admin();
        admin.setEmail(email);       // Устанавливаем email
        admin.setPassword(password); // Устанавливаем пароль
        admin.setSuperAdmin(isSuperAdmin); // Устанавливаем флаг Super Admin
        if (cinemaId != null) {
            admin.setCinema(cinemaRepository.findById(cinemaId).orElse(null));
        }
        adminRepository.save(admin); // Сохраняем администратора
        return "redirect:/superadmin"; // Перенаправляем обратно на панель супер-админа
    }


    @PostMapping("/superadmin/delete-admin")
    public String deleteAdmin(Long adminId) {
        adminRepository.deleteById(adminId);
        return "redirect:/superadmin";
    }

    @GetMapping("/superadmin/logout")
    public String logoutSuperAdmin(HttpSession session) {
        session.removeAttribute("superAdminUser"); // Удаление атрибута текущего супер-админа из сессии
        return "redirect:/"; // Перенаправляем на страницу входа супер-админа
    }

}
