package com.example.proyecto_ejemplo_api_reservas.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentRequest {
    @NotNull
    private LocalDate date;

    @NotNull
    private LocalTime time;

    @NotNull
    private Long userId;

    @NotNull
    private Long professionalId;
}