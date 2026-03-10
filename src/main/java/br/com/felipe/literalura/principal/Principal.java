package br.com.felipe.literalura.principal;

import br.com.felipe.literalura.service.ConsumoApi;
import br.com.felipe.literalura.service.ConverteDados;
import br.com.felipe.literalura.service.LivroService;
import br.com.felipe.literalura.dto.DadosLivro;
import br.com.felipe.literalura.model.Livro;
import br.com.felipe.literalura.model.Autor;

import java.util.List;
import java.util.Scanner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Principal implements CommandLineRunner {

    private final ConsumoApi consumo;
    private final ConverteDados conversor;
    private final LivroService livroService;

    private final Scanner leitura = new Scanner(System.in);

    public Principal(ConsumoApi consumo, ConverteDados conversor, LivroService livroService){
        this.consumo = consumo;
        this.conversor = conversor;
        this.livroService = livroService;
    }

    @Override
    public void run(String... args) {
        int opcao = -1;

        while(opcao != 0){
            System.out.println("""
                    1 - Buscar livro
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em determinado ano
                    5 - Listar livros em determinado idioma
                    0 - Sair
                    """);

            opcao = leitura.nextInt();
            leitura.nextLine();

            switch(opcao){
                case 1 -> buscarLivro();
                case 2 -> listarLivros();
                case 3 -> listarAutores();
                case 4 -> listarAutoresVivos();
                case 5 -> listarLivrosPorIdioma();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void buscarLivro(){
        System.out.println("Digite o nome do livro:");
        String nomeLivro = leitura.nextLine();

        String url = "https://gutendex.com/books/?search=" + nomeLivro.replace(" ","%20");
        String json = consumo.obterDados(url);

        if(json != null){
            try {
                String primeiroLivroJson = json.split("\"results\":")[1].split("],")[0] + "]";
                DadosLivro[] livros = conversor.obterDados(primeiroLivroJson, DadosLivro[].class);
                if(livros != null && livros.length > 0){
                    Livro livroSalvo = livroService.salvarLivro(livros[0]);
                    if(livroSalvo != null){
                        System.out.println("Livro salvo: " + livroSalvo.getTitulo());
                    } else {
                        System.out.println("Erro ao salvar o livro.");
                    }
                }
            } catch(Exception e){
                System.out.println("Erro ao processar JSON da API.");
            }
        } else {
            System.out.println("Erro ao consumir API.");
        }
    }

    private void listarLivros(){
        List<Livro> livros = livroService.listarLivros();
        livros.forEach(l -> System.out.println(l.getTitulo() + " - " + l.getIdioma() + " - Autor: " + l.getAutor().getNome()));
    }

    private void listarAutores(){
        List<Autor> autores = livroService.listarAutores();
        autores.forEach(a -> System.out.println(a.getNome() + " (" + a.getAnoNascimento() + " - " + a.getAnoFalecimento() + ")"));
    }

    private void listarAutoresVivos(){
        System.out.println("Digite o ano:");
        int ano = leitura.nextInt();
        leitura.nextLine();

        List<Autor> autores = livroService.listarAutoresVivosEm(ano);
        autores.forEach(a -> System.out.println(a.getNome()));
    }

    private void listarLivrosPorIdioma(){
        System.out.println("Digite o idioma:");
        String idioma = leitura.nextLine();

        List<Livro> livros = livroService.listarLivrosPorIdioma(idioma);
        livros.forEach(l -> System.out.println(l.getTitulo() + " - " + l.getIdioma()));
    }
}