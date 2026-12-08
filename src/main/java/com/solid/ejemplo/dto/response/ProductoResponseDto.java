package com.solid.ejemplo.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoResponseDto {

    private Long id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
    private Long proveedorId;
    private String proveedorNombre;
    private Long categoriaId;
    private String categoriaNombre;
}
