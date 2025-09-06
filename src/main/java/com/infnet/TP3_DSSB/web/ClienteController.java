package com.infnet.TP3_DSSB.web;

import com.infnet.TP3_DSSB.domain.Cliente;
import com.infnet.TP3_DSSB.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteRepository repo;

    @GetMapping
    public List<Cliente> list() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Cliente get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Cliente " + id + " não encontrado"));
    }

    @PostMapping
    public ResponseEntity<Cliente> create(@RequestBody @Valid Cliente c, UriComponentsBuilder uri) {
        Cliente saved = repo.save(c);
        URI location = uri.path("/api/clientes/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public Cliente update(@PathVariable Long id, @RequestBody @Valid Cliente c) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Cliente " + id + " não encontrado");
        c.setId(id);
        return repo.save(c);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Cliente " + id + " não encontrado");
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}