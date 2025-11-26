package com.example.proyecto_ejemplo_api_reservas.repository;

import com.example.proyecto_ejemplo_api_reservas.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}