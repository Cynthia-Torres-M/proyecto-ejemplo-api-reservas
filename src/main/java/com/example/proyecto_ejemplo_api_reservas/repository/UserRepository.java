package com.example.proyecto_ejemplo_api_reservas.repository;

import com.example.proyecto_ejemplo_api_reservas.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}