package com.example.bar.controllers;

import com.example.bar.factory.NodeRequest;
import com.example.bar.model.Bar;
import com.example.bar.persistence.CrudRepository;
import com.example.bar.service.BarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bars")
public class BarsController {

    private final CrudRepository<Bar, Long> barsRepository;
    private final BarService barService;

    public BarsController(CrudRepository<Bar, Long> barsRepository, BarService barService) {
        this.barsRepository = barsRepository;
        this.barService = barService;
    }

    @GetMapping
    public List<Bar> getAllBars() {
        return barsRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bar> getBarById(@PathVariable Long id) {
        return barsRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Bar> createBar(@RequestBody NodeRequest request) {
        return new ResponseEntity<>(barService.createBar(request), HttpStatus.CREATED);
    }
}
