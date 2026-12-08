package com.solid.ejemplo.dto.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProveedorResponseDto {

    private Long id;
    private String nombre;
    private String email;
    private String telefono;
    private String direccion;
}
