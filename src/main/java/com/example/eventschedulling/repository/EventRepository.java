package com.example.eventschedulling.repository;

import com.example.eventschedulling.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {}
