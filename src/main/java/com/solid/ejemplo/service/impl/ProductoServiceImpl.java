package com.solid.ejemplo.service.impl;

import com.solid.ejemplo.dto.request.ProductoRequestDto;
import com.solid.ejemplo.dto.response.ProductoResponseDto;
import com.solid.ejemplo.exception.ResourceNotFoundException;
import com.solid.ejemplo.mapper.ProductoMapper;
import com.solid.ejemplo.model.Categoria;
import com.solid.ejemplo.model.Producto;
import com.solid.ejemplo.model.Proveedor;
import com.solid.ejemplo.repository.CategoriaRepository;
import com.solid.ejemplo.repository.ProductoRepository;
import com.solid.ejemplo.repository.ProveedorRepository;
import com.solid.ejemplo.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final ProveedorRepository proveedorRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoMapper productoMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponseDto> obtenerTodos() {
        return productoRepository.findAll().stream().map(productoMapper::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponseDto obtenerPorId(Long id) {
        return productoMapper.toResponseDto(buscarPorId(id));
    }

    @Override
    @Transactional
    public ProductoResponseDto crear(ProductoRequestDto request) {
        Proveedor proveedor = buscarProveedor(request.getProveedorId());
        Categoria categoria = buscarCategoria(request.getCategoriaId());
        Producto producto = productoMapper.toEntity(request, proveedor, categoria);
        return productoMapper.toResponseDto(productoRepository.save(producto));
    }

    @Override
    @Transactional
    public ProductoResponseDto actualizar(Long id, ProductoRequestDto request) {
        Producto producto = buscarPorId(id);
        Proveedor proveedor = buscarProveedor(request.getProveedorId());
        Categoria categoria = buscarCategoria(request.getCategoriaId());
        productoMapper.updateEntityFromDto(producto, request, proveedor, categoria);
        return productoMapper.toResponseDto(productoRepository.save(producto));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        productoRepository.delete(buscarPorId(id));
    }

    private Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con el id: " + id));
    }

    private Proveedor buscarProveedor(Long id) {
        return proveedorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor asociado no encontrado con el id: " + id));
    }

    private Categoria buscarCategoria(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría asociada no encontrada con el id: " + id));
    }
}
