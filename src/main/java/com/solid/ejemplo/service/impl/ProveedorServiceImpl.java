package com.solid.ejemplo.service.impl;

import com.solid.ejemplo.dto.request.ProveedorRequestDto;
import com.solid.ejemplo.dto.response.ProveedorResponseDto;
import com.solid.ejemplo.exception.BusinessException;
import com.solid.ejemplo.exception.ResourceNotFoundException;
import com.solid.ejemplo.mapper.ProveedorMapper;
import com.solid.ejemplo.model.Proveedor;
import com.solid.ejemplo.repository.ProductoRepository;
import com.solid.ejemplo.repository.ProveedorRepository;
import com.solid.ejemplo.service.ProveedorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;
    private final ProductoRepository productoRepository;
    private final ProveedorMapper proveedorMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ProveedorResponseDto> obtenerTodos() {
        return proveedorRepository.findAll().stream().map(proveedorMapper::toResponseDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProveedorResponseDto obtenerPorId(Long id) {
        return proveedorMapper.toResponseDto(buscarPorId(id));
    }

    @Override
    @Transactional
    public ProveedorResponseDto crear(ProveedorRequestDto request) {
        if (proveedorRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Ya existe un proveedor registrado con el correo: " + request.getEmail());
        }
        return proveedorMapper.toResponseDto(proveedorRepository.save(proveedorMapper.toEntity(request)));
    }

    @Override
    @Transactional
    public ProveedorResponseDto actualizar(Long id, ProveedorRequestDto request) {
        Proveedor proveedor = buscarPorId(id);
        if (!proveedor.getEmail().equalsIgnoreCase(request.getEmail())
                && proveedorRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("El correo " + request.getEmail() + " ya está en uso por otro proveedor.");
        }
        proveedorMapper.updateEntityFromDto(proveedor, request);
        return proveedorMapper.toResponseDto(proveedorRepository.save(proveedor));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Proveedor proveedor = buscarPorId(id);
        if (productoRepository.existsByProveedor_Id(id)) {
            throw new BusinessException("No se puede eliminar el proveedor porque tiene productos asociados.");
        }
        proveedorRepository.delete(proveedor);
    }

    private Proveedor buscarPorId(Long id) {
        return proveedorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con el id: " + id));
    }
}
