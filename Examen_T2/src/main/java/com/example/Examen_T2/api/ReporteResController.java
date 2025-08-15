package com.example.Examen_T2.api;

import com.example.Examen_T2.service.ReporteService;
import com.example.Examen_T2.entity.Cancion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/reportes")
@CrossOrigin(origins = "*")
public class ReporteResController {
    @Autowired
    private ReporteService reporteService;

    @GetMapping("/genero/{genero}")
    public ResponseEntity<?> cancionesPorGenero(@PathVariable String genero) {
        List<Cancion> canciones = reporteService.cancionesPorGenero(genero);
        int total = canciones.stream().mapToInt(c -> c.getNumeroReproducciones()).sum();
        Map<String, Object> response = new HashMap<>();
        response.put("canciones", canciones);
        response.put("totalReproducciones", total);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/estadisticas")
    public ResponseEntity<?> estadisticas() {
        return ResponseEntity.ok(reporteService.estadisticasGenerales());
    }

    @GetMapping("/top-artistas/{limite}")
    public ResponseEntity<?> topArtistas(@PathVariable int limite) {
        return ResponseEntity.ok(reporteService.topArtistas(limite));
    }
}
