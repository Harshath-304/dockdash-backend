package com.example.demo.controller;

import com.example.demo.entity.SystemUser;
import com.example.demo.repository.SystemUserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final SystemUserRepository userRepository;

    public UserController(SystemUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/carriers")
    public List<String> getCarriers() {
        return userRepository.findByRole(SystemUser.UserRole.CARRIER_PARTNER)
                .stream()
                .map(SystemUser::getUsername)
                .collect(Collectors.toList());
    }
}
