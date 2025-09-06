package com.infnet.TP3_DSSB.web;

import com.infnet.TP3_DSSB.domain.Produto;
import com.infnet.TP3_DSSB.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoRepository repo;

    @GetMapping
    public List<Produto> list() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Produto get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Produto " + id + " não encontrado"));
    }

    @PostMapping
    public ResponseEntity<Produto> create(@RequestBody @Valid Produto p, UriComponentsBuilder uri) {
        Produto saved = repo.save(p);
        URI location = uri.path("/api/produtos/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public Produto update(@PathVariable Long id, @RequestBody @Valid Produto p) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Produto " + id + " não encontrado");
        p.setId(id);
        return repo.save(p);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Produto " + id + " não encontrado");
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}