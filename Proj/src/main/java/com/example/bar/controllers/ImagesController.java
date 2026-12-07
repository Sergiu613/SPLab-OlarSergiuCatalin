package com.example.bar.controllers;

import com.example.bar.image.ImageContent;
import com.example.bar.image.ImageService;
import com.example.bar.model.BarComponent;
import com.example.bar.model.CocktailImage;
import com.example.bar.persistence.CrudRepository;
import com.example.bar.service.NodeNotFoundException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/images")
public class ImagesController {

    private final CrudRepository<BarComponent, Long> nodesRepository;
    private final ImageService imageService;

    public ImagesController(CrudRepository<BarComponent, Long> nodesRepository, ImageService imageService) {
        this.nodesRepository = nodesRepository;
        this.imageService = imageService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
        BarComponent node = nodesRepository.findById(id)
                .orElseThrow(() -> new NodeNotFoundException(id));
        if (!(node instanceof CocktailImage image)) {
            throw new IllegalArgumentException("Nodul " + id + " nu este o imagine");
        }
        ImageContent content = imageService.forUrl(image.getUrl());
        byte[] bytes = content.getBytes();
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(content.getContentType()))
                .body(bytes);
    }
}
