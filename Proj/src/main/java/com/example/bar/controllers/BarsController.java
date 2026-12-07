package com.example.bar.controllers;

import com.example.bar.model.Bar;
import com.example.bar.persistence.CrudRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bars")
public class BarsController {

    private final CrudRepository<Bar, Long> barsRepository;

    public BarsController(CrudRepository<Bar, Long> barsRepository) {
        this.barsRepository = barsRepository;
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
}
