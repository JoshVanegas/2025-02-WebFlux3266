package com.comfe.tallerElectiva.repository;

import com.comfe.tallerElectiva.model.CarritoDeCompras;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CarritoDeComprasRepository extends JpaRepository<CarritoDeCompras, Long> {
    List<CarritoDeCompras> findByUsuarioIdUsuario(Long usuarioId);
    Optional<CarritoDeCompras> findByIdCarritoAndUsuarioIdUsuario(Long idCarrito, Long usuarioId);
}