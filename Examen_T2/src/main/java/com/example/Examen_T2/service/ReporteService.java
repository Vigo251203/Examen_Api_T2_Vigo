package com.example.Examen_T2.service;

import com.example.Examen_T2.entity.Artista;
import com.example.Examen_T2.entity.Cancion;
import com.example.Examen_T2.repository.ArtistaRepository;
import com.example.Examen_T2.repository.CancionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

    @Service
public class ReporteService {
    @Autowired
    private CancionRepository cancionRepository;
    @Autowired
    private ArtistaRepository artistaRepository;

    public List<Cancion> cancionesPorGenero(String genero) {
        return cancionRepository.findByGeneroMusical(genero);
    }

    public Map<String, Object> estadisticasGenerales() {
        Map<String, Object> result = new HashMap<>();

        List<Cancion> topCancion = cancionRepository.findTopByOrderByNumeroReproduccionesDesc();
        result.put("cancionMasReproducida", topCancion.isEmpty() ? null : topCancion.get(0));

        List<Artista> topArtista = artistaRepository.findTopByCanciones();
        result.put("artistaConMasCanciones", topArtista.isEmpty() ? null : topArtista.get(0));

        List<Object[]> promedios = cancionRepository.promedioDuracionPorGenero();
        List<Map<String, Object>> promedioDuracionPorGenero = new ArrayList<>();
        for (Object[] row : promedios) {
            Map<String, Object> map = new HashMap<>();
            map.put("genero", row[0]);
            map.put("promedioDuracion", row[1]);
            promedioDuracionPorGenero.add(map);
        }
        result.put("promedioDuracionPorGenero", promedioDuracionPorGenero);

        List<Object[]> totales = cancionRepository.totalReproduccionesPorPais();
        List<Map<String, Object>> totalReproduccionesPorPais = new ArrayList<>();
        for (Object[] row : totales) {
            Map<String, Object> map = new HashMap<>();
            map.put("pais", row[0]);
            map.put("totalReproducciones", row[1]);
            totalReproduccionesPorPais.add(map);
        }
        result.put("totalReproduccionesPorPais", totalReproduccionesPorPais);

        return result;
    }

    public List<Map<String, Object>> topArtistas(int limite) {
        List<Object[]> data = artistaRepository.topArtistasPorReproducciones();
        List<Map<String, Object>> result = new ArrayList<>();
        for (int i = 0; i < Math.min(limite, data.size()); i++) {
            Artista artista = (Artista) data.get(i)[0];
            Long total = (Long) data.get(i)[1];
            Map<String, Object> map = new HashMap<>();
            map.put("artista", artista);
            map.put("totalReproducciones", total);
            result.add(map);
        }
        return result;
    }
}
