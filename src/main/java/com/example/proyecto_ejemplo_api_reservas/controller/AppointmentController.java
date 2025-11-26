package com.example.proyecto_ejemplo_api_reservas.controller;

import com.example.proyecto_ejemplo_api_reservas.dto.AppointmentRequest;
import com.example.proyecto_ejemplo_api_reservas.dto.GenericResponse;
import com.example.proyecto_ejemplo_api_reservas.model.Appointment;
import com.example.proyecto_ejemplo_api_reservas.model.Professional;
import com.example.proyecto_ejemplo_api_reservas.model.User;
import com.example.proyecto_ejemplo_api_reservas.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<GenericResponse> create(@Valid @RequestBody AppointmentRequest request) {
        // map request -> entity
        Appointment appointment = Appointment.builder()
                .date(request.getDate())
                .time(request.getTime())
                .user(User.builder().id(request.getUserId()).build())
                .professional(Professional.builder().id(request.getProfessionalId()).build())
                .build();

        Appointment saved = service.createAppointment(appointment);
        return ResponseEntity.ok(new GenericResponse("Appointment created", saved));
    }

    @GetMapping
    public ResponseEntity<List<Appointment>> list() {
        return ResponseEntity.ok(service.getAllAppointments());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GenericResponse> delete(@PathVariable Long id) {
        service.deleteAppointment(id);
        return ResponseEntity.ok(new GenericResponse("Appointment deleted", null));
    }
}