package com.cinema.sistema.service;

import com.cinema.sistema.model.Analise;
import com.cinema.sistema.model.Filme;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class FilmeService {
    
    // Lista em memória para armazenar filmes
    private List<Filme> filmes = new ArrayList<>();
    private AtomicLong contadorId = new AtomicLong(1);
    private AtomicLong contadorAnaliseId = new AtomicLong(1);
    
    // Construtor - adiciona alguns filmes para teste
    public FilmeService() {
        // Filmes iniciais para teste
        adicionarFilme(new Filme(contadorId.getAndIncrement(), 
            "O Poderoso Chefão", 
            "Uma família mafiosa luta para estabelecer sua supremacia nos Estados Unidos depois da Segunda Guerra Mundial.", 
            "Drama", 1972));
        
        adicionarFilme(new Filme(contadorId.getAndIncrement(), 
            "Matrix", 
            "Um hacker descobrira a verdade sobre sua realidade e sua luta contra seus captores.", 
            "Ficção Científica", 1999));
    }
    
    // Métodos para filmes
    public List<Filme> listarTodosFilmes() {
        return new ArrayList<>(filmes);
    }
    
    public Filme buscarFilmePorId(Long id) {
        return filmes.stream()
                .filter(filme -> filme.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public void adicionarFilme(Filme filme) {
        filme.setId(contadorId.getAndIncrement());
        filmes.add(filme);
    }
    
    // Métodos para análises
    public void adicionarAnalise(Long filmeId, Analise analise) {
        Filme filme = buscarFilmePorId(filmeId);
        if (filme != null) {
            analise.setId(contadorAnaliseId.getAndIncrement());
            filme.adicionarAnalise(analise);
        }
    }
    
    public double calcularMediaNotas(Filme filme) {
        if (filme.getAnalises().isEmpty()) {
            return 0.0;
        }
        
        double soma = filme.getAnalises().stream()
                .mapToInt(Analise::getNota)
                .sum();
        
        return soma / filme.getAnalises().size();
    }
}