package com.solid.ejemplo.service;

import com.solid.ejemplo.dto.request.CategoriaRequestDto;
import com.solid.ejemplo.dto.response.CategoriaResponseDto;

import java.util.List;

public interface CategoriaService {

    List<CategoriaResponseDto> obtenerTodos();

    CategoriaResponseDto obtenerPorId(Long id);

    CategoriaResponseDto crear(CategoriaRequestDto request);

    CategoriaResponseDto actualizar(Long id, CategoriaRequestDto request);

    void eliminar(Long id);
}
