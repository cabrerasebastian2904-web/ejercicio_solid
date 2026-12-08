package com.solid.ejemplo.repository;

import com.solid.ejemplo.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    boolean existsByProveedor_Id(Long proveedorId);

    boolean existsByCategoria_Id(Long categoriaId);
}
