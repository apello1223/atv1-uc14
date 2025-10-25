package com.cinema.sistema.controller;

import com.cinema.sistema.model.Analise;
import com.cinema.sistema.model.Filme;
import com.cinema.sistema.service.FilmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FilmeController {
    
    @Autowired
    private FilmeService filmeService;
    
    // Página inicial - Lista de filmes
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("filmes", filmeService.listarTodosFilmes());
        return "index";
    }
    
    // Formulário para cadastrar novo filme
    @GetMapping("/filmes/novo")
    public String mostrarFormularioNovoFilme(Model model) {
        model.addAttribute("filme", new Filme());
        return "cadastrar-filme";
    }
    
    // Processar cadastro de filme
    @PostMapping("/filmes")
    public String cadastrarFilme(@ModelAttribute Filme filme) {
        filmeService.adicionarFilme(filme);
        return "redirect:/";
    }
    
    // Detalhes do filme + análises
    @GetMapping("/filmes/{id}")
    public String detalhesFilme(@PathVariable Long id, Model model) {
        Filme filme = filmeService.buscarFilmePorId(id);
        if (filme != null) {
            model.addAttribute("filme", filme);
            model.addAttribute("analise", new Analise());
            model.addAttribute("mediaNotas", filmeService.calcularMediaNotas(filme));
            return "detalhes-filme";
        }
        return "redirect:/";
    }
    
    // Adicionar análise ao filme
    @PostMapping("/filmes/{id}/analises")
    public String adicionarAnalise(@PathVariable Long id, 
                                  @ModelAttribute Analise analise) {
        filmeService.adicionarAnalise(id, analise);
        return "redirect:/filmes/" + id;
    }
}