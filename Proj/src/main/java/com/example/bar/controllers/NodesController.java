package com.example.bar.controllers;

import com.example.bar.model.BarComponent;
import com.example.bar.persistence.CrudRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nodes")
public class NodesController {

    private final CrudRepository<BarComponent, Long> nodesRepository;

    public NodesController(CrudRepository<BarComponent, Long> nodesRepository) {
        this.nodesRepository = nodesRepository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<BarComponent> getNodeById(@PathVariable Long id) {
        return nodesRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
