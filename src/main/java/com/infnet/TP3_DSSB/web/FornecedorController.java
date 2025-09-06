package com.infnet.TP3_DSSB.web;

import com.infnet.TP3_DSSB.domain.Fornecedor;
import com.infnet.TP3_DSSB.repository.FornecedorRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/fornecedores")
@RequiredArgsConstructor
public class FornecedorController {

    private final FornecedorRepository repo;

    @GetMapping
    public List<Fornecedor> list() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Fornecedor get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Fornecedor " + id + " não encontrado"));
    }

    @PostMapping
    public ResponseEntity<Fornecedor> create(@RequestBody @Valid Fornecedor f,
                                             UriComponentsBuilder uri) {
        Fornecedor saved = repo.save(f);
        URI location = uri.path("/api/fornecedores/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public Fornecedor update(@PathVariable Long id, @RequestBody @Valid Fornecedor f) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Fornecedor " + id + " não encontrado");
        f.setId(id);
        return repo.save(f);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Fornecedor " + id + " não encontrado");
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}