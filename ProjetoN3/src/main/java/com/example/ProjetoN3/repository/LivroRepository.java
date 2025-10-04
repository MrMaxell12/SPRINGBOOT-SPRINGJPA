package com.example.ProjetoN3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ProjetoN3.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
