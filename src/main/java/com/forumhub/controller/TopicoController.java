package com.forumhub.controller;

import com.forumhub.dto.DadosCadastroTopico;
import com.forumhub.model.Topico;
import com.forumhub.repository.TopicoRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")

public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository){
        this.repository = repository;
    }

    @PostMapping
    public Topico criar(@RequestBody DadosCadastroTopico dados){

        Topico topico = new Topico(
                dados.titulo(),
                dados.mensagem(),
                dados.autor(),
                dados.curso()
        );

        return repository.save(topico);
    }

    @GetMapping
    public List<Topico> listar(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Topico buscar(@PathVariable Long id){
        return repository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Topico atualizar(@PathVariable Long id, @RequestBody Topico dados){

        Topico topico = repository.findById(id).orElseThrow();

        topico = new Topico(
                dados.getTitulo(),
                dados.getMensagem(),
                dados.getAutor(),
                dados.getCurso()
        );

        return repository.save(topico);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        repository.deleteById(id);
    }
}