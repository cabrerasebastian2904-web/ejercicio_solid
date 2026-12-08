package com.solid.ejemplo.service;

import com.solid.ejemplo.dto.request.ProductoRequestDto;
import com.solid.ejemplo.dto.response.ProductoResponseDto;

import java.util.List;

public interface ProductoService {

    List<ProductoResponseDto> obtenerTodos();

    ProductoResponseDto obtenerPorId(Long id);

    ProductoResponseDto crear(ProductoRequestDto request);

    ProductoResponseDto actualizar(Long id, ProductoRequestDto request);

    void eliminar(Long id);
}
