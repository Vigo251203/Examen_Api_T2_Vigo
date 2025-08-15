package com.example.Examen_T2.controller;

import com.example.Examen_T2.service.ArtistaService;
import com.example.Examen_T2.service.CancionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private ArtistaService artistaService;
    @Autowired
    private CancionService cancionService;

    @GetMapping("/")
    public String home(){
        return "index";

    }


}
