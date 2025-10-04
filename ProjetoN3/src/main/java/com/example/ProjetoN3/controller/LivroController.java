package com.example.ProjetoN3.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.ProjetoN3.model.Livro;
import com.example.ProjetoN3.repository.LivroRepository;

@RestController
@RequestMapping("/livros") // todos os caminhos começam com /livros
public class LivroController {

    // ACHO Q AGORA VAI DAR CERTO TOMARA A DEUS

    @Autowired
    private LivroRepository repository;

    // SALVAR UM LIVRO (TAVA  DANDO ERRO MAS ARRUMEI)
    @PostMapping
    public Livro salvarLivro(@RequestBody Livro livro) {
        return repository.save(livro);
    }

    // LISTAR TODOS OS LIVROS
    @GetMapping
    public List<Livro> listarLivros() {
        return repository.findAll();
    }

    // BUSCAR LIVRO POR ID
    @GetMapping("/{id}")
    public Livro buscarLivro(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // ATUALIZAR LIVRO (GLÓRIA A DEUS FUNGOU AQUI TMB)
    @PutMapping("/{id}")
    public Livro atualizarLivro(@PathVariable Long id, @RequestBody Livro livroAtualizado) {
        return repository.findById(id)
                .map(livro -> {
                    livro.setTitulo(livroAtualizado.getTitulo());
                    livro.setAutor(livroAtualizado.getAutor());
                    livro.setCodigoIsbn(livroAtualizado.getCodigoIsbn());
                    livro.setPreco(livroAtualizado.getPreco());
                    livro.setAnoPublicacao(livroAtualizado.getAnoPublicacao());
                    return repository.save(livro);
                }).orElse(null);
    }

    // DELETAR LIVRO (VAPO)
    @DeleteMapping("/{id}")
    public void deletarLivro(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
