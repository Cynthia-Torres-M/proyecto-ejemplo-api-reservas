package com.example.proyecto_ejemplo_api_reservas.service.impl;

import com.example.proyecto_ejemplo_api_reservas.exception.ResourceNotFoundException;
import com.example.proyecto_ejemplo_api_reservas.model.Appointment;
import com.example.proyecto_ejemplo_api_reservas.model.Professional;
import com.example.proyecto_ejemplo_api_reservas.model.User;
import com.example.proyecto_ejemplo_api_reservas.repository.AppointmentRepository;
import com.example.proyecto_ejemplo_api_reservas.repository.ProfessionalRepository;
import com.example.proyecto_ejemplo_api_reservas.repository.UserRepository;
import com.example.proyecto_ejemplo_api_reservas.service.AppointmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final ProfessionalRepository professionalRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  UserRepository userRepository,
                                  ProfessionalRepository professionalRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
        this.professionalRepository = professionalRepository;
    }

    @Override
    @Transactional
    public Appointment createAppointment(Appointment appointment) {
        Long userId = appointment.getUser().getId();
        Long profId = appointment.getProfessional().getId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Professional prof = professionalRepository.findById(profId)
                .orElseThrow(() -> new ResourceNotFoundException("Professional not found"));

        appointment.setUser(user);
        appointment.setProfessional(prof);
        return appointmentRepository.save(appointment);
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @Override
    @Transactional
    public void deleteAppointment(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Appointment not found");
        }
        appointmentRepository.deleteById(id);
    }
}