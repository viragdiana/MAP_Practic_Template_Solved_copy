package org.example;

import org.example.controller.ConsoleController;
import org.example.model.Tribute;
import org.example.model.Event;
import org.example.model.Gift;
import org.example.repository.JsonRepository;
import org.example.repository.Repository;
import org.example.service.TributeService;
import org.example.service.EventService;

public class Main {
    public static void main(String[] args) {
        Repository<Tribute> tributeRepository = new JsonRepository<>("tributes.json", Tribute.class);
        Repository<Event> eventRepository = new JsonRepository<>("events.json", Event.class);
        Repository<Gift> giftRepository = new JsonRepository<>("gifts.json", Gift.class);

        TributeService tributeService = new TributeService(tributeRepository);
        EventService eventService = new EventService(eventRepository);

        new ConsoleController(tributeService, eventService, giftRepository).run();
    }
}
