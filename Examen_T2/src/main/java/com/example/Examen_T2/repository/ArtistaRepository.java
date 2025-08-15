package com.example.Examen_T2.repository;

import com.example.Examen_T2.entity.Artista;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ArtistaRepository extends CrudRepository<Artista, Long> {
    Optional<Artista> findByNombre(String nombre);

    @Query("SELECT a FROM Artista a ORDER BY SIZE(a.canciones) DESC")
    List<Artista> findTopByReproducciones();

    // Top artistas por total de reproducciones
    @Query("SELECT a, SUM(c.numeroReproducciones) as total " +
            "FROM Cancion c JOIN c.artista a " +
            "GROUP BY a ORDER BY total DESC")
    List<Object[]> topArtistasPorReproducciones();

    @Query("SELECT a.nombre, COUNT(c) as totalCanciones " +
            "FROM Cancion c " +
            "JOIN c.artista a " +
            "GROUP BY a.id, a.nombre " +
            "ORDER BY totalCanciones DESC")
    List<Artista> findTopByCanciones();
}

