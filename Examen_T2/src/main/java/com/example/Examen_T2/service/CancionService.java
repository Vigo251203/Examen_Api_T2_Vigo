package com.example.Examen_T2.service;

import com.example.Examen_T2.entity.Cancion;
import com.example.Examen_T2.repository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CancionService {

    @Autowired
    private CancionRepository cancionRepository;

    public Cancion createCancion(Cancion cancion) {
        if (cancion.getTitulo() == null || cancion.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("El título de la canción es obligatorio");
        }

        if (cancion.getArtista() == null || cancion.getArtista().getId() == null) {
            throw new IllegalArgumentException("La canción debe estar asociada a un artista válido");
        }

        if (existsByTitleAndArtista(cancion.getTitulo().trim(), cancion.getArtista().getId())) {
            throw new IllegalArgumentException("Ya existe una canción con el título '"
                    + cancion.getTitulo() + "' para este artista");
        }

        cancion.setTitulo(cancion.getTitulo().trim());

        return cancionRepository.save(cancion);
    }

    public List<Cancion> getAllCanciones() {
        List<Cancion> canciones = new ArrayList<>();
        cancionRepository.findAll().forEach(canciones::add);
        return canciones;
    }

    public Optional<Cancion> getCancionById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return cancionRepository.findById(id);
    }

    public Optional<Cancion> getCancionByTitleAndArtista(String titulo, Long artistaId) {
        if (titulo == null || titulo.trim().isEmpty() || artistaId == null || artistaId <= 0) {
            return Optional.empty();
        }
        return cancionRepository.findByTituloAndArtistaId(titulo.trim(), artistaId);
    }

    public Cancion updateCancion(Long id, Cancion cancionDetails) {
        Optional<Cancion> existingCancion = cancionRepository.findById(id);

        if (existingCancion.isEmpty()) {
            throw new RuntimeException("Canción no encontrada con ID: " + id);
        }

        Cancion cancion = existingCancion.get();

        if (cancionDetails.getTitulo() != null && !cancionDetails.getTitulo().trim().isEmpty()) {
            String newTitle = cancionDetails.getTitulo().trim();

            if (!newTitle.equalsIgnoreCase(cancion.getTitulo())
                    && existsByTitleAndArtista(newTitle, cancion.getArtista().getId())) {
                throw new IllegalArgumentException("Ya existe una canción con el título: " + newTitle);
            }

            cancion.setTitulo(newTitle);
        }

        if (cancionDetails.getDuracionSegundos() != null && cancionDetails.getDuracionSegundos() > 0) {
            cancion.setDuracionSegundos(cancionDetails.getDuracionSegundos());
        }

        return cancionRepository.save(cancion);
    }

    public boolean deleteCancion(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        if (!cancionRepository.existsById(id)) {
            return false;
        }

        cancionRepository.deleteById(id);
        return true;
    }

    public boolean existsById(Long id) {
        return id != null && id > 0 && cancionRepository.existsById(id);
    }

    public boolean existsByTitleAndArtista(String titulo, Long artistaId) {
        if (titulo == null || titulo.trim().isEmpty() || artistaId == null || artistaId <= 0) {
            return false;
        }
        return cancionRepository.findByTituloAndArtistaId(titulo.trim(), artistaId).isPresent();
    }

    public List<Cancion> searchCancionesByTitle(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllCanciones();
        }

        List<Cancion> allCanciones = getAllCanciones();
        return allCanciones.stream()
                .filter(c -> c.getTitulo().toLowerCase().contains(searchTerm.toLowerCase().trim()))
                .toList();
    }
}
