package com.example.Examen_T2.service;

import com.example.Examen_T2.entity.Artista;
import com.example.Examen_T2.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ArtistaService {

    @Autowired
    private ArtistaRepository artistaRepository;

    public Artista createArtista(Artista artista) {
        if (artista.getNombreArtista() == null || artista.getNombreArtista().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del artista es obligatorio");
        }

        if (existsByName(artista.getNombreArtista().trim())) {
            throw new IllegalArgumentException("Ya existe un artista con el nombre: " + artista.getNombreArtista());
        }

        artista.setNombreArtista(artista.getNombreArtista().trim());

        if (artista.getGeneroMusical() != null) {
            artista.setGeneroMusical(artista.getGeneroMusical().trim());
        }

        return artistaRepository.save(artista);
    }

    public List<Artista> getAllArtistas() {
        List<Artista> artistas = new ArrayList<>();
        artistaRepository.findAll().forEach(artistas::add);
        return artistas;
    }

    public Optional<Artista> getArtistaById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return artistaRepository.findById(id);
    }

    public Optional<Artista> getArtistaByName(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return Optional.empty();
        }
        return artistaRepository.findByNombre(nombre.trim());
    }

    public Artista updateArtista(Long id, Artista artistaDetails) {
        Optional<Artista> existingArtista = artistaRepository.findById(id);

        if (existingArtista.isEmpty()) {
            throw new RuntimeException("Artista no encontrado con ID: " + id);
        }

        Artista artista = existingArtista.get();

        if (artistaDetails.getNombreArtista() != null && !artistaDetails.getNombreArtista().trim().isEmpty()) {
            String newName = artistaDetails.getNombreArtista().trim();

            if (!newName.equalsIgnoreCase(artista.getNombreArtista()) && existsByName(newName)) {
                throw new IllegalArgumentException("Ya existe un artista con el nombre: " + newName);
            }

            artista.setNombreArtista(newName);
        }

        if (artistaDetails.getGeneroMusical() != null) {
            artista.setGeneroMusical(artistaDetails.getGeneroMusical().trim());
        }

        return artistaRepository.save(artista);
    }

    public boolean deleteArtista(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        if (!artistaRepository.existsById(id)) {
            return false;
        }

        artistaRepository.deleteById(id);
        return true;
    }

    public boolean existsById(Long id) {
        return id != null && id > 0 && artistaRepository.existsById(id);
    }

    public boolean existsByName(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        return artistaRepository.findByNombre(nombre.trim()).isPresent();
    }

    public List<Artista> searchArtistasByName(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllArtistas();
        }

        List<Artista> allArtistas = getAllArtistas();
        return allArtistas.stream()
                .filter(artista -> artista.getNombreArtista().toLowerCase().contains(searchTerm.toLowerCase().trim()))
                .toList();
    }
}
