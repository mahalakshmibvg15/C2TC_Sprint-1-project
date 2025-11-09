package com.tnsif.placementservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tnsif.placementservice.entity.Placement;
import com.tnsif.placementservice.service.PlacementService;

import java.util.List;

@RestController
@RequestMapping("/placements")
@CrossOrigin(origins = "http://localhost:3000")
public class PlacementController {

    @Autowired
    private PlacementService service;

    @GetMapping
    public List<Placement> getAllPlacements() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Placement getPlacementById(@PathVariable int id) {
        return service.getById(id);
    }

    @PostMapping
    public Placement createPlacement(@RequestBody Placement placement) {
        return service.save(placement);
    }

    @PutMapping("/{id}")
    public Placement updatePlacement(@PathVariable int id, @RequestBody Placement placement) {
        placement.setId(id);
        return service.update(placement);
    }

    @DeleteMapping("/{id}")
    public String deletePlacement(@PathVariable int id) {
        service.delete(id);
        return( "Placement with ID " + id + " deleted successfully!");}
}
