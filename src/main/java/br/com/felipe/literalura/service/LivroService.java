package br.com.felipe.literalura.service;

import br.com.felipe.literalura.dto.DadosLivro;
import br.com.felipe.literalura.model.Autor;
import br.com.felipe.literalura.model.Livro;
import br.com.felipe.literalura.repository.AutorRepository;
import br.com.felipe.literalura.repository.LivroRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public LivroService(LivroRepository livroRepository, AutorRepository autorRepository){
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public Livro salvarLivro(DadosLivro dadosLivro) {
        // Criar autor
        Autor autor = new Autor(dadosLivro.getAutor().getNome(),
                dadosLivro.getAutor().getAnoNascimento(),
                dadosLivro.getAutor().getAnoFalecimento());

        // Salvar autor no banco (evita duplicidade simples)
        List<Autor> autoresExistentes = autorRepository.findAll();
        for (Autor a : autoresExistentes) {
            if (a.getNome().equalsIgnoreCase(autor.getNome())) {
                autor = a; // usa o autor existente
                break;
            }
        }
        autorRepository.save(autor);

        // Criar livro
        Livro livro = new Livro(dadosLivro.getTitulo(), dadosLivro.getIdioma(), autor);
        return livroRepository.save(livro);
    }

    public List<Livro> listarLivros() {
        return livroRepository.findAll();
    }

    public List<Autor> listarAutores() {
        return autorRepository.findAll();
    }

    public List<Autor> listarAutoresVivosEm(int ano) {
        return autorRepository.findAll()
                .stream()
                .filter(a -> a.getAnoNascimento() <= ano &&
                        (a.getAnoFalecimento() == null || a.getAnoFalecimento() >= ano))
                .toList();
    }

    public List<Livro> listarLivrosPorIdioma(String idioma) {
        return livroRepository.findAll()
                .stream()
                .filter(l -> l.getIdioma().equalsIgnoreCase(idioma))
                .toList();
    }
}