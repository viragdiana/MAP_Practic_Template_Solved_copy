package org.example.controller;

import org.example.model.Gift;
import org.example.repository.Repository;
import org.example.service.TributeService;
import org.example.service.EventService;

public class ConsoleController {
    private final TributeService tributeService;
    private final EventService eventService;
    private final Repository<Gift> giftRepository;

    public ConsoleController(TributeService tributeService, EventService eventService,
                             Repository<Gift> giftRepository) {
        this.tributeService = tributeService;
        this.eventService = eventService;
        this.giftRepository = giftRepository;
    }

    public void run() {
        showAll();
    }

    // TODO TASK 1: change the texts, then compare the output with the PDF
    private void showAll() {
        System.out.println("Tributes loaded: " + tributeService.getAll().size());
        System.out.println("Events loaded: " + eventService.getAll().size());
        System.out.println("Gifts loaded: " + giftRepository.findAll().size());
        tributeService.getAll().forEach(System.out::println);
    }
    // TODO >>> STOP! COMMIT TASK 1 NOW <<<  git add . && git commit -m "Task 1: read JSON and print data" && git push
}
