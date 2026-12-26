package org.example.service;

import org.example.model.Event;
import org.example.repository.Repository;

import java.util.List;

public class EventService {
    private final Repository<Event> eventRepository;

    public EventService(Repository<Event> eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAll() {
        return eventRepository.findAll();
    }
    public List<Event> getFirst(int count) {
        return eventRepository.findAll().stream()
                .limit(count)
                .toList();
    }

    public int computePoints(Event event) {
        return switch (event.getType()) {
            case FOUND_SUPPLIES -> event.getPoints() + 2 * event.getDay();
            case INJURED -> event.getPoints() - event.getDay();
            case ATTACK -> event.getPoints() * 2 + event.getDay();
            case HELPED_ALLY -> event.getPoints() + 5;
            case SPONSORED -> event.getPoints() + 10;

        };
    }
}
