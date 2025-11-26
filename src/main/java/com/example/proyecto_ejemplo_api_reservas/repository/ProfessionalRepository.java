package com.example.proyecto_ejemplo_api_reservas.repository;

import com.example.proyecto_ejemplo_api_reservas.model.Professional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessionalRepository extends JpaRepository<Professional, Long> {
}