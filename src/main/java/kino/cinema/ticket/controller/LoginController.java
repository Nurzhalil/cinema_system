package kino.cinema.ticket.controller;

import jakarta.servlet.http.HttpSession;
import kino.cinema.ticket.entity.Admin;
import kino.cinema.ticket.entity.User;

import kino.cinema.ticket.repository.AdminRepository;
import kino.cinema.ticket.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.HashMap;
import java.util.Map;

@Controller
public class LoginController {

    private final UserRepository userRepository;
    private final AdminRepository adminRepository;

    public LoginController(UserRepository userRepository,AdminRepository adminRepository) {
        this.userRepository = userRepository;
        this.adminRepository = adminRepository;
    }

    @GetMapping("/login")
    public String showLoginForm(){
        return "login";
    }

    @PostMapping("/login")
    public String login(String email, String password, HttpSession session){
        Admin admin = adminRepository.findByEmail(email).orElse(null);
        if (admin != null && admin.getPassword().equals(password)) {
            if (admin.isSuperAdmin()) {
                session.setAttribute("currentAdmin", admin);
                return "redirect:/superadmin"; // Перенаправление на супер-админ панель
            } else {
                session.setAttribute("currentAdmin", admin);
                return "redirect:/admin/" + admin.getCinema().getId(); // Перенаправление на панель кинотеатра
            }
        }

        User user = userRepository.findByEmail(email).orElse(null);
        if(user != null && user.getPassword().equals(password)){
            session.setAttribute("currentUser", user);
            return "redirect:/dashboard";
        }else {
            return "redirect:/login";
        }
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("currentUser"); // Удаление атрибута текущего пользователя из сессии
        return "redirect:/"; // Перенаправляем на страницу входа после выхода
    }

    @GetMapping("/check-auth")
    public ResponseEntity<Map<String, Object>> checkAuth(HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        Map<String, Object> response = new HashMap<>();
        if (currentUser != null) {
            response.put("authenticated", true);
            response.put("user", currentUser);
        } else {
            response.put("authenticated", false);
        }
        return ResponseEntity.ok(response);
    }
}
