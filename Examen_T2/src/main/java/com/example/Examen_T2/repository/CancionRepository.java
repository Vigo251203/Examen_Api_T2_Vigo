package com.example.Examen_T2.repository;

import com.example.Examen_T2.entity.Cancion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CancionRepository extends CrudRepository<Cancion, Long> {
    Optional<Cancion> findByTituloAndArtistaId(String titulo, Long artistaId);

    @Query("SELECT c FROM Cancion c WHERE LOWER(c.artista.generoMusical) = LOWER(:genero)")
    List<Cancion> findCancionesByGenero(String genero);

    // Canción más reproducida
    List<Cancion> findTopByOrderByNumeroReproduccionesDesc();

    // Promedio duración por género
    @Query("SELECT c.artista.generoMusical, AVG(c.duracion) " +
            "FROM Cancion c GROUP BY c.artista.generoMusical")
    List<Object[]> promedioDuracionPorGenero();

    // Total de reproducciones por país
    @Query("SELECT c.artista.paisOrigen, SUM(c.numeroReproducciones) " +
            "FROM Cancion c GROUP BY c.artista.paisOrigen")
    List<Object[]> totalReproduccionesPorPais();

    @Query("SELECT c FROM Cancion c " +
            "JOIN c.artista a " +
            "WHERE a.genero = :genero")
    List<Cancion> findByGeneroMusical(@Param("genero") String genero);

}
