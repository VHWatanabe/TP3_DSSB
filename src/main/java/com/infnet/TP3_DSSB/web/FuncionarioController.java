package com.infnet.TP3_DSSB.web;

import com.infnet.TP3_DSSB.domain.Funcionario;
import com.infnet.TP3_DSSB.repository.FuncionarioRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/funcionarios")
@RequiredArgsConstructor
public class FuncionarioController {

    private final FuncionarioRepository repo;

    @GetMapping
    public List<Funcionario> list() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Funcionario get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Funcionario " + id + " não encontrado"));
    }

    @PostMapping
    public ResponseEntity<Funcionario> create(@RequestBody @Valid Funcionario f,
                                              UriComponentsBuilder uri) {
        Funcionario saved = repo.save(f);
        URI location = uri.path("/api/funcionarios/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public Funcionario update(@PathVariable Long id, @RequestBody @Valid Funcionario f) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Funcionario " + id + " não encontrado");
        f.setId(id);
        return repo.save(f);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Funcionario " + id + " não encontrado");
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}