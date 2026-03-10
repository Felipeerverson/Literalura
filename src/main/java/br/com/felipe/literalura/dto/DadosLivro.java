package br.com.felipe.literalura.dto;

public class DadosLivro {
    private String titulo;
    private String idioma;
    private DadosAutor autor; // <-- importante!

    public DadosLivro() {}

    public DadosLivro(String titulo, String idioma, DadosAutor autor){
        this.titulo = titulo;
        this.idioma = idioma;
        this.autor = autor;
    }

    public String getTitulo() { return titulo; }
    public String getIdioma() { return idioma; }
    public DadosAutor getAutor() { return autor; } // <-- getter necessário
}