package com.comfe.tallerElectiva.service;

import com.comfe.tallerElectiva.model.Comentario;
import com.comfe.tallerElectiva.repository.ComentarioRepository;
import com.comfe.tallerElectiva.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ComentarioService {

    @Autowired
    private ComentarioRepository comentarioRepository;

    public List<Comentario> findAll() {
        return comentarioRepository.findAll();
    }

    public List<Comentario> findByFechaDesde(String fecha) {
        // Validar fecha usando DateUtils
        if (!DateUtils.esFechaValida(fecha)) {
            throw new RuntimeException("Fecha no válida: " + fecha);
        }
        return comentarioRepository.findByFechaGreaterThanEqual(fecha);
    }

    public List<Comentario> findByProductoId(Long productoId) {
        return comentarioRepository.findByProductoIdProducto(productoId);
    }

    public List<Comentario> findByUsuarioId(Long usuarioId) {
        return comentarioRepository.findByUsuarioIdUsuario(usuarioId);
    }

    public Comentario save(Comentario comentario) {
        // Establecer fecha actual si no viene
        if (comentario.getFecha() == null || comentario.getFecha().isEmpty()) {
            comentario.setFecha(DateUtils.fechaActual());
        }

        // Validar fecha
        if (!DateUtils.esFechaValida(comentario.getFecha())) {
            throw new RuntimeException("Fecha del comentario no válida");
        }

        return comentarioRepository.save(comentario);
    }

    public void deleteById(Long id) {
        comentarioRepository.deleteById(id);
    }
}
