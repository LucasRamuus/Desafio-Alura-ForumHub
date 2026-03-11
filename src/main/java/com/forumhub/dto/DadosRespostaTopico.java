package com.forumhub.dto;

import java.time.LocalDateTime;

public record DadosRespostaTopico(

        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        String autor,
        String curso

) {}