package com.forumhub.service;

import com.forumhub.model.Topico;
import com.forumhub.repository.TopicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicoService {

    private final TopicoRepository repository;

    public TopicoService(TopicoRepository repository){
        this.repository = repository;
    }

    public Topico criarTopico(Topico topico){
        return repository.save(topico);
    }

    public List<Topico> listarTopicos(){
        return repository.findAll();
    }

    public Topico buscarPorId(Long id){
        return repository.findById(id).orElseThrow();
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}