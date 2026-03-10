package br.com.felipe.literalura.model;

import jakarta.persistence.*;

@Entity
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String idioma;
    private Integer numeroDownloads;

    @ManyToOne
    private Autor autor;

    public Livro() {}

    // Construtor novo com 3 parâmetros
    public Livro(String titulo, String idioma, Autor autor){
        this.titulo = titulo;
        this.idioma = idioma;
        this.autor = autor;
        this.numeroDownloads = 0; // valor padrão
    }

    // Construtor completo se quiser
    public Livro(String titulo, String idioma, Integer numeroDownloads, Autor autor){
        this.titulo = titulo;
        this.idioma = idioma;
        this.numeroDownloads = numeroDownloads;
        this.autor = autor;
    }

    // Getters e Setters
    public String getTitulo() { return titulo; }
    public String getIdioma() { return idioma; }
    public Integer getNumeroDownloads() { return numeroDownloads; }
    public Autor getAutor() { return autor; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public void setNumeroDownloads(Integer numeroDownloads) { this.numeroDownloads = numeroDownloads; }
    public void setAutor(Autor autor) { this.autor = autor; }
}