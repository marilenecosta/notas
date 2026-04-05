package com.example.notas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.notas.model.Nota;
import com.example.notas.model.NotaService;

@Controller
public class PaginaController {

    @Autowired
    private NotaService notaService;

    // Página inicial
    @GetMapping("/")
    public String index() {
        return "index";
    }

    // Página de cadastro de nota
    @GetMapping("/nota")
    public String formNota(Model model) {
        model.addAttribute("nota", new Nota());
        return "nota"; 
    }

    // Salvar nota
    @PostMapping("/nota")
    public String postNota(@ModelAttribute Nota nota, Model model) {
        notaService.inserirNota(nota);
        return "sucesso";
    }

    // 🔥 LISTAR NOTAS (NOVO)
    @GetMapping("/notas")
    public String listarNotas(Model model) {
        model.addAttribute("notas", notaService.listarNotas());
        return "listarnota";
    }
}