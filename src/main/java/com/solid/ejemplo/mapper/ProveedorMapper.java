package com.solid.ejemplo.mapper;

import com.solid.ejemplo.dto.request.ProveedorRequestDto;
import com.solid.ejemplo.dto.response.ProveedorResponseDto;
import com.solid.ejemplo.model.Proveedor;
import org.springframework.stereotype.Component;

@Component
public class ProveedorMapper {

    public Proveedor toEntity(ProveedorRequestDto dto) {
        if (dto == null) {
            return null;
        }
        return Proveedor.builder()
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                .telefono(dto.getTelefono())
                .direccion(dto.getDireccion())
                .build();
    }

    public ProveedorResponseDto toResponseDto(Proveedor entity) {
        if (entity == null) {
            return null;
        }
        return ProveedorResponseDto.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .email(entity.getEmail())
                .telefono(entity.getTelefono())
                .direccion(entity.getDireccion())
                .build();
    }

    public void updateEntityFromDto(Proveedor entity, ProveedorRequestDto dto) {
        if (entity != null && dto != null) {
            entity.setNombre(dto.getNombre());
            entity.setEmail(dto.getEmail());
            entity.setTelefono(dto.getTelefono());
            entity.setDireccion(dto.getDireccion());
        }
    }
}
