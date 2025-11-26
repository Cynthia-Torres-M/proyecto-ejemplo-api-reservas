package com.example.proyecto_ejemplo_api_reservas.controller;

import com.example.proyecto_ejemplo_api_reservas.model.User;
import com.example.proyecto_ejemplo_api_reservas.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<User> create(@RequestBody User u) {
        return ResponseEntity.ok(repo.save(u));
    }

    @GetMapping
    public ResponseEntity<List<User>> list() {
        return ResponseEntity.ok(repo.findAll());
    }
}
