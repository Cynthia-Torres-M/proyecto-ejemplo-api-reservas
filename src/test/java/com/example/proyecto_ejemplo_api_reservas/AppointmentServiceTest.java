package com.example.proyecto_ejemplo_api_reservas;

import com.example.proyecto_ejemplo_api_reservas.model.Appointment;
import com.example.proyecto_ejemplo_api_reservas.model.Professional;
import com.example.proyecto_ejemplo_api_reservas.model.User;
import com.example.proyecto_ejemplo_api_reservas.repository.AppointmentRepository;
import com.example.proyecto_ejemplo_api_reservas.repository.ProfessionalRepository;
import com.example.proyecto_ejemplo_api_reservas.repository.UserRepository;
import com.example.proyecto_ejemplo_api_reservas.service.impl.AppointmentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

class AppointmentServiceTest {

    private AppointmentRepository appointmentRepo;
    private UserRepository userRepo;
    private ProfessionalRepository profRepo;
    private AppointmentServiceImpl service;

    @BeforeEach
    void setUp() {
        appointmentRepo = Mockito.mock(AppointmentRepository.class);
        userRepo = Mockito.mock(UserRepository.class);
        profRepo = Mockito.mock(ProfessionalRepository.class);
        service = new AppointmentServiceImpl(appointmentRepo, userRepo, profRepo);
    }

    @Test
    void createAppointment_success() {
        User u = User.builder().id(1L).name("Test").email("t@e.com").build();
        Professional p = Professional.builder().id(1L).name("Pro").specialty("S").build();

        when(userRepo.findById(1L)).thenReturn(java.util.Optional.of(u));
        when(profRepo.findById(1L)).thenReturn(java.util.Optional.of(p));
        when(appointmentRepo.save(any(Appointment.class))).thenAnswer(i -> i.getArgument(0));

        Appointment a = Appointment.builder()
                .date(LocalDate.now())
                .time(LocalTime.now())
                .user(u)
                .professional(p)
                .build();

        Appointment saved = service.createAppointment(a);
        assertThat(saved).isNotNull();
        verify(appointmentRepo, times(1)).save(any(Appointment.class));
    }

    @Test
    void getAllAppointments_empty() {
        when(appointmentRepo.findAll()).thenReturn(Collections.emptyList());
        assertThat(service.getAllAppointments()).isEmpty();
    }
}