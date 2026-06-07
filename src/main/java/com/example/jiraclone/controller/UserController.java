package com.example.jiraclone.controller;

import com.example.jiraclone.User;
import com.example.jiraclone.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 1. Получить список всех пользователей (GET http://localhost:8080/api/users)
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 2. Создать (зарегистрировать) нового пользователя (POST в БД мы сделаем через SQL)
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userRepository.save(user);
    }
}
