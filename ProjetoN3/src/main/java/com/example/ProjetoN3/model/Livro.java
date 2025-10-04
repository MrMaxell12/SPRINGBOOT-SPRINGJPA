package com.example.ProjetoN3.model;

import jakarta.persistence.*; 
import java.time.LocalDate;   

@Entity 
public class Livro {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    private String titulo;
    private String autor;
    private String codigoIsbn;
    private Double preco;
    private LocalDate anoPublicacao;

    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getCodigoIsbn() { return codigoIsbn; }
    public void setCodigoIsbn(String codigoIsbn) { this.codigoIsbn = codigoIsbn; }

    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }

    public LocalDate getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(LocalDate anoPublicacao) { this.anoPublicacao = anoPublicacao; }
}
