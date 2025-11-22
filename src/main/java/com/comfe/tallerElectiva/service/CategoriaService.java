package com.comfe.tallerElectiva.service;

import com.comfe.tallerElectiva.model.Categoria;
import com.comfe.tallerElectiva.repository.CategoriaRepository;
import com.comfe.tallerElectiva.utils.Normalize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> findById(Long id) {
        return categoriaRepository.findById(id);
    }

    public Optional<Categoria> findByNombre(String nombre) {
        return categoriaRepository.findByNombre(nombre);
    }

    public List<Categoria> buscarPorNombre(String nombre) {
        String nombreNormalizado = Normalize.normalizar(nombre);
        return categoriaRepository.findAll().stream()
                .filter(categoria -> Normalize.normalizar(categoria.getNombre()).contains(nombreNormalizado))
                .collect(Collectors.toList());
    }

    public Categoria save(Categoria categoria) {
        // Validar que el nombre no esté vacío
        if (categoria.getNombre() == null || categoria.getNombre().trim().isEmpty()) {
            throw new RuntimeException("El nombre de la categoría no puede estar vacío");
        }

        // Normalizar el nombre para consistencia
        categoria.setNombre(categoria.getNombre().trim());

        return categoriaRepository.save(categoria);
    }

    public Categoria actualizarCategoria(Long id, Categoria categoriaActualizada) {
        return categoriaRepository.findById(id)
                .map(categoriaExistente -> {
                    categoriaExistente.setNombre(categoriaActualizada.getNombre());
                    return categoriaRepository.save(categoriaExistente);
                })
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
    }

    public void deleteById(Long id) {
        // Verificar si la categoría tiene productos antes de eliminar
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        if (!categoria.getProductos().isEmpty()) {
            throw new RuntimeException("No se puede eliminar la categoría porque tiene productos asociados");
        }

        categoriaRepository.deleteById(id);
    }

    public boolean existeCategoria(String nombre) {
        return categoriaRepository.findByNombre(nombre).isPresent();
    }

    public int contarProductosEnCategoria(Long categoriaId) {
        return categoriaRepository.findById(categoriaId)
                .map(categoria -> categoria.getProductos().size())
                .orElse(0);
    }
}