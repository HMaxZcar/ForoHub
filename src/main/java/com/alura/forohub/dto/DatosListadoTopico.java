package com.alura.forohub.dto;

import com.alura.forohub.domain.Topico;

public record DatosListadoTopico(
        Long id,
        String titulo,
        String autor,
        String curso
) {
    public DatosListadoTopico(Topico topico) {
        this(topico.getId(), topico.getTitulo(), topico.getAutor(), topico.getCurso());
    }
}