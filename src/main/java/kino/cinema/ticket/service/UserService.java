package kino.cinema.ticket.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import kino.cinema.ticket.dto.UserDTO;
import kino.cinema.ticket.entity.User;
import kino.cinema.ticket.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<UserDTO> getAllUser() {
        List<User> users = userRepository.findAll();

        List<UserDTO> userDTOs = new ArrayList<>();
        for (User user : users){
            UserDTO userDTO = new UserDTO(user.getUsername(), user.getEmail());
            userDTOs.add(userDTO);
        }

        return userDTOs;
    }

    public void createUser(User user){
        userRepository.save(user);

    }

    
}
