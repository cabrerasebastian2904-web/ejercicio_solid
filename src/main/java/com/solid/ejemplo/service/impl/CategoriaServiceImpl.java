package com.solid.ejemplo.service.impl;

import com.solid.ejemplo.dto.request.CategoriaRequestDto;
import com.solid.ejemplo.dto.response.CategoriaResponseDto;
import com.solid.ejemplo.exception.BusinessException;
import com.solid.ejemplo.exception.ResourceNotFoundException;
import com.solid.ejemplo.mapper.CategoriaMapper;
import com.solid.ejemplo.model.Categoria;
import com.solid.ejemplo.repository.CategoriaRepository;
import com.solid.ejemplo.repository.ProductoRepository;
import com.solid.ejemplo.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;
    private final CategoriaMapper categoriaMapper;

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaResponseDto> obtenerTodos() {
        return categoriaRepository.findAll().stream().map(categoriaMapper::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaResponseDto obtenerPorId(Long id) {
        return categoriaMapper.toResponseDto(buscarPorId(id));
    }

    @Override
    @Transactional
    public CategoriaResponseDto crear(CategoriaRequestDto request) {
        if (categoriaRepository.existsByNombre(request.getNombre())) {
            throw new BusinessException("Ya existe una categoría con el nombre: " + request.getNombre());
        }
        return categoriaMapper.toResponseDto(categoriaRepository.save(categoriaMapper.toEntity(request)));
    }

    @Override
    @Transactional
    public CategoriaResponseDto actualizar(Long id, CategoriaRequestDto request) {
        Categoria categoria = buscarPorId(id);
        if (!categoria.getNombre().equalsIgnoreCase(request.getNombre())
                && categoriaRepository.existsByNombre(request.getNombre())) {
            throw new BusinessException("El nombre " + request.getNombre() + " ya está registrado.");
        }
        categoriaMapper.updateEntityFromDto(categoria, request);
        return categoriaMapper.toResponseDto(categoriaRepository.save(categoria));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Categoria categoria = buscarPorId(id);
        if (productoRepository.existsByCategoria_Id(id)) {
            throw new BusinessException("No se puede eliminar la categoría porque tiene productos asociados.");
        }
        categoriaRepository.delete(categoria);
    }

    private Categoria buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con el id: " + id));
    }
}
