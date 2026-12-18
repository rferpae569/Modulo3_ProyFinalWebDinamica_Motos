package com.ProyectoFinalModulo3Parte2.Motos.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.ProyectoFinalModulo3Parte2.Motos.model.moto;
import com.ProyectoFinalModulo3Parte2.Motos.repository.MotoRepository;

@Controller
public class MotoController {

    private final MotoRepository motoRepository;

    public MotoController(MotoRepository motoRepository) {
        this.motoRepository = motoRepository;
    }

    @GetMapping("/")
    public String index(@RequestParam(name = "q", required = false) String query, Model model) {
        List<moto> motos;
        if (query != null && !query.isBlank()) {
            motos = motoRepository.findByMarcaContainingIgnoreCaseOrModeloContainingIgnoreCase(query.trim(), query.trim());
        } else {
            motos = motoRepository.findAll();
        }
        model.addAttribute("motos", motos);
        model.addAttribute("query", query);
        return "index";
    }

    @GetMapping("/motos/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        moto moto = motoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Moto no encontrada: " + id));
        model.addAttribute("moto", moto);
        return "detalle";
    }
}
