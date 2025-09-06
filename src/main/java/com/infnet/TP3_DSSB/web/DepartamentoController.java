package com.infnet.TP3_DSSB.web;

import com.infnet.TP3_DSSB.domain.Departamento;
import com.infnet.TP3_DSSB.repository.DepartamentoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/departamentos")
@RequiredArgsConstructor
public class DepartamentoController {

    private final DepartamentoRepository repo;

    @GetMapping
    public List<Departamento> list() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Departamento get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Departamento " + id + " não encontrado"));
    }

    @PostMapping
    public ResponseEntity<Departamento> create(@RequestBody @Valid Departamento d,
                                               UriComponentsBuilder uri) {
        Departamento saved = repo.save(d);
        URI location = uri.path("/api/departamentos/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public Departamento update(@PathVariable Long id, @RequestBody @Valid Departamento d) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Departamento " + id + " não encontrado");
        d.setId(id);
        return repo.save(d);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Departamento " + id + " não encontrado");
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}