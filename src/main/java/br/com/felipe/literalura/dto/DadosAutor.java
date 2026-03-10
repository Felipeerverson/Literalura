package br.com.felipe.literalura.dto;

public class DadosAutor {
    private String nome;
    private Integer anoNascimento;
    private Integer anoFalecimento;

    public DadosAutor() {}

    public DadosAutor(String nome, Integer anoNascimento, Integer anoFalecimento){
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.anoFalecimento = anoFalecimento;
    }

    public String getNome() { return nome; }
    public Integer getAnoNascimento() { return anoNascimento; }
    public Integer getAnoFalecimento() { return anoFalecimento; }
}