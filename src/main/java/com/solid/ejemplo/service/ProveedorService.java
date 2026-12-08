package com.solid.ejemplo.service;

import com.solid.ejemplo.dto.request.ProveedorRequestDto;
import com.solid.ejemplo.dto.response.ProveedorResponseDto;

import java.util.List;

public interface ProveedorService {

    List<ProveedorResponseDto> obtenerTodos();

    ProveedorResponseDto obtenerPorId(Long id);

    ProveedorResponseDto crear(ProveedorRequestDto request);

    ProveedorResponseDto actualizar(Long id, ProveedorRequestDto request);

    void eliminar(Long id);
}
