package com.solid.ejemplo.service;

import com.solid.ejemplo.dto.request.ProductoRequestDto;
import com.solid.ejemplo.exception.BusinessException;
import com.solid.ejemplo.exception.ResourceNotFoundException;
import com.solid.ejemplo.mapper.CategoriaMapper;
import com.solid.ejemplo.mapper.ProductoMapper;
import com.solid.ejemplo.mapper.ProveedorMapper;
import com.solid.ejemplo.model.Categoria;
import com.solid.ejemplo.model.Proveedor;
import com.solid.ejemplo.repository.CategoriaRepository;
import com.solid.ejemplo.repository.ProductoRepository;
import com.solid.ejemplo.repository.ProveedorRepository;
import com.solid.ejemplo.service.impl.CategoriaServiceImpl;
import com.solid.ejemplo.service.impl.ProductoServiceImpl;
import com.solid.ejemplo.service.impl.ProveedorServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CatalogoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private ProveedorRepository proveedorRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @Mock
    private ProductoMapper productoMapper;

    @Mock
    private ProveedorMapper proveedorMapper;

    @Mock
    private CategoriaMapper categoriaMapper;

    @InjectMocks
    private ProductoServiceImpl productoService;

    @InjectMocks
    private ProveedorServiceImpl proveedorService;

    @InjectMocks
    private CategoriaServiceImpl categoriaService;

    @Test
    void crearProducto_LanzaExcepcionSiProveedorNoExiste() {
        ProductoRequestDto request = ProductoRequestDto.builder()
                .nombre("Teclado")
                .proveedorId(99L)
                .categoriaId(1L)
                .build();
        when(proveedorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> productoService.crear(request));

        verify(productoRepository, never()).save(any());
        verify(categoriaRepository, never()).findById(any());
    }

    @Test
    void eliminarProveedor_LanzaExcepcionSiTieneProductos() {
        when(proveedorRepository.findById(1L)).thenReturn(Optional.of(Proveedor.builder().id(1L).build()));
        when(productoRepository.existsByProveedor_Id(1L)).thenReturn(true);

        assertThrows(BusinessException.class, () -> proveedorService.eliminar(1L));

        verify(proveedorRepository, never()).delete(any(Proveedor.class));
    }

    @Test
    void eliminarCategoria_LanzaExcepcionSiTieneProductos() {
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(Categoria.builder().id(1L).build()));
        when(productoRepository.existsByCategoria_Id(1L)).thenReturn(true);

        assertThrows(BusinessException.class, () -> categoriaService.eliminar(1L));

        verify(categoriaRepository, never()).delete(any(Categoria.class));
    }
}
