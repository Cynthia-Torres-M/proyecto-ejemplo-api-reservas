package com.example.proyecto_ejemplo_api_reservas.controller;

import com.example.proyecto_ejemplo_api_reservas.model.Professional;
import com.example.proyecto_ejemplo_api_reservas.repository.ProfessionalRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professionals")
public class ProfessionalController {
    private final ProfessionalRepository repo;

    public ProfessionalController(ProfessionalRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Professional> create(@RequestBody Professional p) {
        return ResponseEntity.ok(repo.save(p));
    }

    @GetMapping
    public ResponseEntity<List<Professional>> list() {
        return ResponseEntity.ok(repo.findAll());
    }
}
