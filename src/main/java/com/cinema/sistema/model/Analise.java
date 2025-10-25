package com.cinema.sistema.model;

public class Analise {
    private Long id;
    private String analise;
    private Integer nota; // 1-5
    private String autor;
    
    // Construtores
    public Analise() {}
    
    public Analise(Long id, String analise, Integer nota, String autor) {
        this.id = id;
        this.analise = analise;
        this.nota = nota;
        this.autor = autor;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getAnalise() { return analise; }
    public void setAnalise(String analise) { this.analise = analise; }
    
    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
}