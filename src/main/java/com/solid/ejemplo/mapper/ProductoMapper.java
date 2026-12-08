package com.solid.ejemplo.mapper;

import com.solid.ejemplo.dto.request.ProductoRequestDto;
import com.solid.ejemplo.dto.response.ProductoResponseDto;
import com.solid.ejemplo.model.Categoria;
import com.solid.ejemplo.model.Producto;
import com.solid.ejemplo.model.Proveedor;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public Producto toEntity(ProductoRequestDto dto, Proveedor proveedor, Categoria categoria) {
        if (dto == null) {
            return null;
        }
        return Producto.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .precio(dto.getPrecio())
                .stock(dto.getStock())
                .proveedor(proveedor)
                .categoria(categoria)
                .build();
    }

    public ProductoResponseDto toResponseDto(Producto entity) {
        if (entity == null) {
            return null;
        }
        return ProductoResponseDto.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .precio(entity.getPrecio())
                .stock(entity.getStock())
                .proveedorId(entity.getProveedor() != null ? entity.getProveedor().getId() : null)
                .proveedorNombre(entity.getProveedor() != null ? entity.getProveedor().getNombre() : null)
                .categoriaId(entity.getCategoria() != null ? entity.getCategoria().getId() : null)
                .categoriaNombre(entity.getCategoria() != null ? entity.getCategoria().getNombre() : null)
                .build();
    }

    public void updateEntityFromDto(
            Producto entity, ProductoRequestDto dto, Proveedor proveedor, Categoria categoria) {
        if (entity != null && dto != null) {
            entity.setNombre(dto.getNombre());
            entity.setDescripcion(dto.getDescripcion());
            entity.setPrecio(dto.getPrecio());
            entity.setStock(dto.getStock());
            entity.setProveedor(proveedor);
            entity.setCategoria(categoria);
        }
    }
}
