package com.example.proyecto_ejemplo_api_reservas;

import com.example.proyecto_ejemplo_api_reservas.controller.AppointmentController;
import com.example.proyecto_ejemplo_api_reservas.dto.AppointmentRequest;
import com.example.proyecto_ejemplo_api_reservas.model.Appointment;
import com.example.proyecto_ejemplo_api_reservas.model.Professional;
import com.example.proyecto_ejemplo_api_reservas.model.User;
import com.example.proyecto_ejemplo_api_reservas.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class AppointmentControllerTest {

    @Test
    void list_returnsEmpty() {
        AppointmentService service = Mockito.mock(AppointmentService.class);
        when(service.getAllAppointments()).thenReturn(List.of());
        AppointmentController controller = new AppointmentController(service);
        ResponseEntity<List<Appointment>> resp = controller.list();
        assertThat(resp.getBody()).isEmpty();
    }
}
