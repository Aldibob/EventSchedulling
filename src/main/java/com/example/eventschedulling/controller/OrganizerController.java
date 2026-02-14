package com.example.eventschedulling.controller;

import com.example.eventschedulling.model.Organizer;
import com.example.eventschedulling.repository.OrganizerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/organizers")
public class OrganizerController {

    private final OrganizerRepository repo;

    public OrganizerController(OrganizerRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Organizer> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Organizer create(@RequestBody Organizer organizer) {
        return repo.save(organizer);
    }
}

