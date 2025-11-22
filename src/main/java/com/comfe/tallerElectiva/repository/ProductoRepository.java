package com.comfe.tallerElectiva.repository;

import com.comfe.tallerElectiva.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByStockLessThan(int stock);
    List<Producto> findByNombreContainingIgnoreCase(String nombre);
}
