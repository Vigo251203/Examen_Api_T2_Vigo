package com.example.Examen_T2.controller;

import com.example.Examen_T2.entity.Artista;
import com.example.Examen_T2.service.ArtistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/artistas")
public class ArtistaController {

    @Autowired
    private ArtistaService artistaService;

    @GetMapping
    public String listArtistas(Model model) {
        List<Artista> artistas = artistaService.getAllArtistas();

        long totalArtistas = artistas.size();
        long artistasConGenero = artistas.stream().filter(a -> a.getGeneroMusical() != null && !a.getGeneroMusical().isEmpty()).count();
        long artistasSinGenero = totalArtistas - artistasConGenero;

        model.addAttribute("artistas", artistas);
        model.addAttribute("totalArtistas", totalArtistas);
        model.addAttribute("artistasConGenero", artistasConGenero);
        model.addAttribute("artistasSinGenero", artistasSinGenero);
        model.addAttribute("searchTerm", "");
        model.addAttribute("pageTitle", "Gestión de Artistas");
        return "artistas/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("artista", new Artista());
        model.addAttribute("pageTitle", "Crear Nuevo Artista");
        return "artistas/form";
    }

    @PostMapping
    public String createArtista(@ModelAttribute Artista artista, Model model) {
        try {
            artistaService.createArtista(artista);
            model.addAttribute("successMessage", "Artista creado exitosamente");
            return "redirect:/artistas";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al crear artista: " + e.getMessage());
            model.addAttribute("artista", artista);
            return "artistas/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Artista> artista = artistaService.getArtistaById(id);
        if (artista.isEmpty()) {
            model.addAttribute("errorMessage", "Artista no encontrado");
            return "redirect:/artistas";
        }
        model.addAttribute("artista", artista.get());
        model.addAttribute("pageTitle", "Editar Artista");
        model.addAttribute("isEdit", true);
        return "artistas/form";
    }

    @PostMapping("/{id}")
    public String updateArtista(@PathVariable Long id, @ModelAttribute Artista artista, Model model) {
        try {
            artistaService.updateArtista(id, artista);
            model.addAttribute("successMessage", "Artista actualizado exitosamente");
            return "redirect:/artistas";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error al actualizar artista: " + e.getMessage());
            model.addAttribute("artista", artista);
            model.addAttribute("isEdit", true);
            return "artistas/form";
        }
    }

    @GetMapping("/{id}")
    public String viewArtista(@PathVariable Long id, Model model) {
        Optional<Artista> artista = artistaService.getArtistaById(id);
        if (artista.isEmpty()) {
            model.addAttribute("errorMessage", "Artista no encontrado");
            return "redirect:/artistas";
        }
        Artista artistaObj = artista.get();
        model.addAttribute("artista", artistaObj);
        model.addAttribute("pageTitle", "Detalles del Artista");
        return "artistas/detail";
    }

    @PostMapping("/{id}/delete")
    public String deleteArtista(@PathVariable Long id, Model model) {
        try {
            artistaService.deleteArtista(id);
            model.addAttribute("successMessage", "Artista eliminado exitosamente");
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", "Error al eliminar artista: " + e.getMessage());
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Error inesperado al eliminar artista");
        }
        return "redirect:/artistas";
    }
}
