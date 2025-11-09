package com.tnsif.placementservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.placementservice.entity.Placement;
import com.tnsif.placementservice.repository.PlacementRepository;
import java.util.List;
import java.util.Optional;

@Service
public class PlacementService {

    @Autowired
    private PlacementRepository repo;

    public List<Placement> getAll() {
        return repo.findAll();
    }

    public Placement getById(int id) {
        Optional<Placement> placement = repo.findById(id);
        return placement.orElse(null);
    }

    public Placement save(Placement placement) {
        return repo.save(placement);
    }

    public Placement update(Placement placement) {
        return repo.save(placement);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}
