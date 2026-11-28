package br.edu.atitus.geopoint.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.atitus.geopoint.dtos.PointRequest;
import br.edu.atitus.geopoint.entities.Point;
import br.edu.atitus.geopoint.services.PointService;

@RestController
@RequestMapping("/api/points")
@CrossOrigin(origins = "*")
public class PointController {

    private final PointService pointService;

    public PointController(PointService pointService) {
        this.pointService = pointService;
    }

    
    @PostMapping
    public ResponseEntity<Point> insertPoint(@RequestBody PointRequest pointRequest) {
        Point point = pointService.insert(pointRequest);
        return ResponseEntity.status(201).body(point);
    }

    
    @GetMapping
    public ResponseEntity<List<Point>> findAllPoints() {
        List<Point> lista = pointService.findAll();
        return ResponseEntity.ok(lista);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Point> findPointById(@PathVariable UUID id) {
        Point point = pointService.findById(id);
        return ResponseEntity.ok(point);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Point> updatePoint(@PathVariable UUID id,
                                             @RequestBody PointRequest pointRequest) {
        Point point = pointService.update(id, pointRequest);
        return ResponseEntity.ok(point);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePoint(@PathVariable UUID id) {
        pointService.delete(id);
        return ResponseEntity.noContent().build();
    }
}