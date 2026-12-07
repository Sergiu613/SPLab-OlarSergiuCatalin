package com.example.bar.controllers;

import com.example.bar.factory.NodeRequest;
import com.example.bar.model.BarComponent;
import com.example.bar.persistence.CrudRepository;
import com.example.bar.service.BarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nodes")
public class NodesController {

    private final CrudRepository<BarComponent, Long> nodesRepository;
    private final BarService barService;

    public NodesController(CrudRepository<BarComponent, Long> nodesRepository, BarService barService) {
        this.nodesRepository = nodesRepository;
        this.barService = barService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<BarComponent> getNodeById(@PathVariable Long id) {
        return nodesRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{parentId}/children")
    public ResponseEntity<BarComponent> addChild(@PathVariable Long parentId, @RequestBody NodeRequest request) {
        return new ResponseEntity<>(barService.addChild(parentId, request), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNode(@PathVariable Long id) {
        barService.deleteNode(id);
        return ResponseEntity.noContent().build();
    }
}
