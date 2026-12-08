package com.solid.ejemplo.mapper;

import com.solid.ejemplo.dto.request.CategoriaRequestDto;
import com.solid.ejemplo.dto.response.CategoriaResponseDto;
import com.solid.ejemplo.model.Categoria;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {

    public Categoria toEntity(CategoriaRequestDto dto) {
        if (dto == null) {
            return null;
        }
        return Categoria.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .build();
    }

    public CategoriaResponseDto toResponseDto(Categoria entity) {
        if (entity == null) {
            return null;
        }
        return CategoriaResponseDto.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .build();
    }

    public void updateEntityFromDto(Categoria entity, CategoriaRequestDto dto) {
        if (entity != null && dto != null) {
            entity.setNombre(dto.getNombre());
            entity.setDescripcion(dto.getDescripcion());
        }
    }
}
