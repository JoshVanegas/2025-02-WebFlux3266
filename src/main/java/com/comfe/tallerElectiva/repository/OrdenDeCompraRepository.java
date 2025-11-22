package com.comfe.tallerElectiva.repository;

import com.comfe.tallerElectiva.model.OrdenDeCompra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrdenDeCompraRepository extends JpaRepository<OrdenDeCompra, Long> {
    List<OrdenDeCompra> findByUsuarioIdUsuario(Long usuarioId);
}
