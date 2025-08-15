package com.example.Examen_T2.controller;

import com.example.Examen_T2.entity.Cancion;
import com.example.Examen_T2.entity.Artista;
import com.example.Examen_T2.service.CancionService;
import com.example.Examen_T2.service.ArtistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/canciones")
public class CancionController {

    @Autowired
    private CancionService cancionService;

    @Autowired
    private ArtistaService artistaService;

    @GetMapping
    public String listCanciones(Model model) {
        List<Cancion> canciones = cancionService.getAllCanciones();

        long totalCanciones = canciones.size();
        long cancionesConDuracion = canciones.stream().filter(c -> c.getDuracionSegundos() != null && c.getDuracionSegundos() > 0).count();
        long cancionesSinDuracion = totalCanciones - cancionesConDuracion;

        model.addAttribute("canciones", canciones);
        model.addAttribute("totalCanciones", totalCanciones);
        model.addAttribute("cancionesConDuracion", cancionesConDuracion);
        model.addAttribute("cancionesSinDuracion", cancionesSinDuracion);
        model.addAttribute("searchTerm", "");
        model.addAttribute("pageTitle", "Gestión de Canciones");
        return "canciones/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("cancion", new Cancion());
        model.addAttribute("artistas", artistaService.getAllArtistas());
        model.addAttribute("pageTitle", "Crear Nueva Canción");
        return "canciones/form";
    }

    @PostMapping
    public String createCancion(@ModelAttribute Cancion cancion, Model model) {
        try {
            cancionService.createCancion(cancion);
            model.addAttribute("successMessage", "Canción creada exitosamente");
            return "redirect:/canciones";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al crear canción: " + e.getMessage());
            model.addAttribute("cancion", cancion);
            model.addAttribute("artistas", artistaService.getAllArtistas());
            return "canciones/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Cancion> cancion = cancionService.getCancionById(id);
        if (cancion.isEmpty()) {
            model.addAttribute("errorMessage", "Canción no encontrada");
            return "redirect:/canciones";
        }
        model.addAttribute("cancion", cancion.get());
        model.addAttribute("artistas", artistaService.getAllArtistas());
        model.addAttribute("pageTitle", "Editar Canción");
        model.addAttribute("isEdit", true);
        return "canciones/form";
    }

    @PostMapping("/{id}")
    public String updateCancion(@PathVariable Long id, @ModelAttribute Cancion cancion, Model model) {
        try {
            cancionService.updateCancion(id, cancion);
            model.addAttribute("successMessage", "Canción actualizada exitosamente");
            return "redirect:/canciones";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al actualizar canción: " + e.getMessage());
            model.addAttribute("cancion", cancion);
            model.addAttribute("artistas", artistaService.getAllArtistas());
            model.addAttribute("isEdit", true);
            return "canciones/form";
        }
    }

    @GetMapping("/{id}")
    public String viewCancion(@PathVariable Long id, Model model) {
        Optional<Cancion> cancion = cancionService.getCancionById(id);
        if (cancion.isEmpty()) {
            model.addAttribute("errorMessage", "Canción no encontrada");
            return "redirect:/canciones";
        }
        model.addAttribute("cancion", cancion.get());
        model.addAttribute("pageTitle", "Detalles de la Canción");
        return "canciones/detail";
    }

    @PostMapping("/{id}/delete")
    public String deleteCancion(@PathVariable Long id, Model model) {
        try {
            cancionService.deleteCancion(id);
            model.addAttribute("successMessage", "Canción eliminada exitosamente");
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", "Error al eliminar canción: " + e.getMessage());
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error inesperado al eliminar canción");
        }
        return "redirect:/canciones";
    }
}
