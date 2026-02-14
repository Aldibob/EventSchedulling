package com.example.eventschedulling.repository;

import com.example.eventschedulling.model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {}
