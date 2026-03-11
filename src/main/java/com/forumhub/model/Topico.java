package com.forumhub.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String mensagem;

    private LocalDateTime dataCriacao;

    private String autor;

    private String curso;

    public Topico(){}

    public Topico(String titulo, String mensagem, String autor, String curso){
        this.titulo = titulo;
        this.mensagem = mensagem;
        this.autor = autor;
        this.curso = curso;
        this.dataCriacao = LocalDateTime.now();
    }

    public Long getId(){ return id; }

    public String getTitulo(){ return titulo; }

    public String getMensagem(){ return mensagem; }

    public String getAutor(){ return autor; }

    public String getCurso(){ return curso; }

    public LocalDateTime getDataCriacao(){ return dataCriacao; }
}