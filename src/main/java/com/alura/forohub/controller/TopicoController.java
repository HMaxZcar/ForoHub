package com.alura.forohub.controller;

import com.alura.forohub.domain.Topico;
import com.alura.forohub.dto.DatosActualizarTopico;
import com.alura.forohub.dto.DatosDetalleTopico;
import com.alura.forohub.dto.DatosListadoTopico;
import com.alura.forohub.dto.DatosRegistroTopico;
import com.alura.forohub.repository.TopicoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    // CREAR
    @PostMapping
    public void registrar(@RequestBody @Valid DatosRegistroTopico datos) {
        repository.save(new Topico(
                datos.titulo(),
                datos.mensaje(),
                datos.autor(),
                datos.curso()
        ));
    }

    // LISTAR
    @GetMapping
    public List<DatosListadoTopico> listar() {
        return repository.findAll()
                .stream()
                .map(DatosListadoTopico::new)
                .toList();
    }

    // DETALLE
    @GetMapping("/{id}")
    public DatosDetalleTopico detallar(@PathVariable Long id) {
        return new DatosDetalleTopico(repository.getReferenceById(id));
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    @Transactional
    public void actualizar(@PathVariable Long id,
                           @RequestBody @Valid DatosActualizarTopico datos) {
        Topico topico = repository.getReferenceById(id);
        topico.actualizar(datos.titulo(), datos.mensaje());
    }

    // ELIMINAR (lógico)
    @DeleteMapping("/{id}")
    @Transactional
    public void eliminar(@PathVariable Long id) {
        Topico topico = repository.getReferenceById(id);
        topico.desactivar();
    }
}
