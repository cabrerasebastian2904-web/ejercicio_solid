package com.solid.ejemplo.dto.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoriaResponseDto {

    private Long id;
    private String nombre;
    private String descripcion;
}
