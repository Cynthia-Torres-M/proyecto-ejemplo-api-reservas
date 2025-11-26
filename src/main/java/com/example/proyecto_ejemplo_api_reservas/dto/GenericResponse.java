package com.example.proyecto_ejemplo_api_reservas.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GenericResponse {
    private String message;
    private Object data;
}
