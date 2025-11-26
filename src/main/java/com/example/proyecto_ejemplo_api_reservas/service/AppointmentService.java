package com.example.proyecto_ejemplo_api_reservas.service;

import com.example.proyecto_ejemplo_api_reservas.model.Appointment;

import java.util.List;

public interface AppointmentService {
    Appointment createAppointment(Appointment appointment);
    List<Appointment> getAllAppointments();
    void deleteAppointment(Long id);
}
