package com.example.eventschedulling.controller;

import com.example.eventschedulling.model.Participant;
import com.example.eventschedulling.repository.ParticipantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/participants")
public class ParticipantController {

    private final ParticipantRepository repo;

    public ParticipantController(ParticipantRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Participant> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Participant create(@RequestBody Participant participant) {
        return repo.save(participant);
    }
}

