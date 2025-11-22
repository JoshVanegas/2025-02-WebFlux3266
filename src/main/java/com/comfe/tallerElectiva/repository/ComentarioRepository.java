package com.comfe.tallerElectiva.repository;

import com.comfe.tallerElectiva.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    List<Comentario> findByFechaGreaterThanEqual(String fecha);
    List<Comentario> findByProductoIdProducto(Long productoId);
    List<Comentario> findByUsuarioIdUsuario(Long usuarioId);
}